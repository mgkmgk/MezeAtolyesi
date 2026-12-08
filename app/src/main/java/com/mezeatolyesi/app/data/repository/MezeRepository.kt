package com.mezeatolyesi.app.data.repository

import android.content.Context
import com.mezeatolyesi.app.data.model.Meze
import com.mezeatolyesi.app.data.model.MezeCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * Offline-first repository that loads bundled assets immediately and optionally
 * syncs updates from an Oracle Server JSON endpoint without requiring Play Store updates.
 */
class MezeRepository(
    private val context: Context,
    private val remoteCatalogUrl: String? = null
) {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(6, TimeUnit.SECONDS)
        .readTimeout(8, TimeUnit.SECONDS)
        .build()

    private val cachedCatalogFile: File
        get() = File(context.filesDir, "recipes_cache.json")

    private val prefs by lazy {
        context.getSharedPreferences("meze_atolyesi_prefs", Context.MODE_PRIVATE)
    }

    suspend fun loadCatalog(): MezeCatalog = withContext(Dispatchers.IO) {
        val localRaw = if (cachedCatalogFile.exists()) {
            cachedCatalogFile.readText()
        } else {
            context.assets.open("recipes.json").bufferedReader().use { it.readText() }
        }
        val localCatalog = json.decodeFromString<MezeCatalog>(localRaw)

        if (!remoteCatalogUrl.isNullOrBlank()) {
            runCatching {
                val request = Request.Builder().url(remoteCatalogUrl).build()
                client.newCall(request).execute().use { response ->
                    if (response.isSuccessful) {
                        val body = response.body?.string()
                        if (!body.isNullOrBlank()) {
                            val remoteCatalog = json.decodeFromString<MezeCatalog>(body)
                            if (remoteCatalog.version >= localCatalog.version && remoteCatalog.mezes.isNotEmpty()) {
                                cachedCatalogFile.writeText(body)
                                return@withContext remoteCatalog
                            }
                        }
                    }
                }
            }
        }
        localCatalog
    }

    fun getFavoriteIds(): Set<String> =
        prefs.getStringSet("favorite_meze_ids", emptySet()) ?: emptySet()

    fun toggleFavorite(mezeId: String): Set<String> {
        val current = getFavoriteIds().toMutableSet()
        if (!current.add(mezeId)) {
            current.remove(mezeId)
        }
        prefs.edit().putStringSet("favorite_meze_ids", current).apply()
        return current
    }

    fun findById(mezes: List<Meze>, id: String): Meze? =
        mezes.firstOrNull { it.id == id }
}
