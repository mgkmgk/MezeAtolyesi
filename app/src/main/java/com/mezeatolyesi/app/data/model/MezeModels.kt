package com.mezeatolyesi.app.data.model

import kotlinx.serialization.Serializable

@Serializable
data class MezeCatalog(
    val version: Int = 1,
    val mezes: List<Meze> = emptyList()
)

@Serializable
data class Meze(
    val id: String,
    val name: String,
    val subtitle: String,
    val origin: String,
    val category: String,
    val tags: List<String> = emptyList(),
    val prepTimeMinutes: Int,
    val difficulty: String = "Kolay",
    val servingsBase: Int = 4,
    val coverImage: String,
    val ingredients: List<Ingredient> = emptyList(),
    val steps: List<RecipeStep> = emptyList(),
    val chefTip: String = "",
    val pairingNote: String = ""
)

@Serializable
data class Ingredient(
    val name: String,
    val amount: Double,
    val unit: String,
    val keyIngredient: String = ""
)

@Serializable
data class RecipeStep(
    val stepNumber: Int,
    val title: String,
    val instruction: String,
    val illustrationKey: String,
    val timerSeconds: Int = 0
)

enum class MezeCategory(
    val id: String,
    val displayName: String,
    val shortName: String
) {
    ALL("all", "Tümü", "Tümü"),
    YOGURTLU("yogurtlu", "Yoğurtlu Mezeler", "Yoğurtlu"),
    ACILI("acili", "Acılı & Baharatlı", "Acılı"),
    ZEYTINYAGLI("zeytinyagli", "Zeytinyağlılar", "Zeytinyağlı"),
    EZMELER("ezmeler", "Ezmeler & Tahinli", "Ezmeler"),
    EGE_OTLARI("ege_otlari", "Peynir & Ege Otları", "Peynir & Ot"),
    DENIZ("deniz", "Deniz Ürünlü Mezeler", "Deniz"),
    ARA_SICAK("ara_sicak", "Ara Sıcaklar & Börekler", "Ara Sıcak"),
    SALATALAR("salatalar", "Salatalar", "Salatalar"),
    KEKLER("kekler", "Kekler", "Kekler"),
    HAMUR_ISLERI("hamur_isleri", "Poğaça & Hamur İşleri", "Hamur İşi"),
    SOSLAR("soslar", "Soslar", "Soslar");

    companion object {
        fun fromId(id: String): MezeCategory =
            entries.firstOrNull { it.id == id } ?: ALL
    }
}
