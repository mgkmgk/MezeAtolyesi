package com.mezeatolyesi.app.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mezeatolyesi.app.data.model.Meze
import com.mezeatolyesi.app.data.model.MezeCategory
import com.mezeatolyesi.app.data.repository.MezeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class MezeUiState(
    val isLoading: Boolean = true,
    val allMezes: List<Meze> = emptyList(),
    val filteredMezes: List<Meze> = emptyList(),
    val featuredMeze: Meze? = null,
    val selectedCategory: MezeCategory = MezeCategory.ALL,
    val selectedQuickTag: String? = null,
    val searchQuery: String = "",
    val favoriteIds: Set<String> = emptySet(),
    val selectedPantryIngredients: Set<String> = emptySet(),
    val availablePantryIngredients: List<String> = emptyList()
)

class MezeViewModel(application: Application) : AndroidViewModel(application) {

    // Oracle Server URL'nizi hazır olduğunda buraya ekleyebilirsiniz:
    // ör. "https://siteniz.com/meze/recipes.json"
    private val repository = MezeRepository(
        context = application.applicationContext,
        remoteCatalogUrl = null
    )

    private val _allMezes = MutableStateFlow<List<Meze>>(emptyList())
    private val _isLoading = MutableStateFlow(true)
    private val _selectedCategory = MutableStateFlow(MezeCategory.ALL)
    private val _selectedQuickTag = MutableStateFlow<String?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _favoriteIds = MutableStateFlow(repository.getFavoriteIds())
    private val _selectedPantry = MutableStateFlow<Set<String>>(emptySet())

    val uiState: StateFlow<MezeUiState> = combine(
        _isLoading,
        _allMezes,
        _selectedCategory,
        _selectedQuickTag,
        _searchQuery,
        _favoriteIds,
        _selectedPantry
    ) { values ->
        val isLoading = values[0] as Boolean
        @Suppress("UNCHECKED_CAST")
        val all = values[1] as List<Meze>
        val category = values[2] as MezeCategory
        val quickTag = values[3] as String?
        val query = values[4] as String
        @Suppress("UNCHECKED_CAST")
        val favorites = values[5] as Set<String>
        @Suppress("UNCHECKED_CAST")
        val pantry = values[6] as Set<String>

        val pantryOptions = all
            .flatMap { it.ingredients }
            .mapNotNull { it.keyIngredient.takeIf(String::isNotBlank) }
            .distinct()
            .sorted()

        val filtered = all.filter { meze ->
            val catMatch = category == MezeCategory.ALL || meze.category == category.id
            val tagMatch = when (quickTag) {
                null -> true
                "favorites" -> meze.id in favorites
                else -> quickTag in meze.tags
            }
            val queryMatch = query.isBlank() ||
                meze.name.contains(query, ignoreCase = true) ||
                meze.subtitle.contains(query, ignoreCase = true) ||
                meze.ingredients.any { it.name.contains(query, ignoreCase = true) }

            val pantryMatch = if (pantry.isEmpty()) {
                true
            } else {
                val mezeKeys = meze.ingredients.map { it.keyIngredient }.toSet()
                pantry.any { it in mezeKeys }
            }
            catMatch && tagMatch && queryMatch && pantryMatch
        }.let { list ->
            if (pantry.isEmpty()) list
            else list.sortedByDescending { meze ->
                val keys = meze.ingredients.map { it.keyIngredient }.toSet()
                pantry.count { it in keys }
            }
        }

        MezeUiState(
            isLoading = isLoading,
            allMezes = all,
            filteredMezes = filtered,
            featuredMeze = all.firstOrNull { it.id == "haydari" } ?: all.firstOrNull(),
            selectedCategory = category,
            selectedQuickTag = quickTag,
            searchQuery = query,
            favoriteIds = favorites,
            selectedPantryIngredients = pantry,
            availablePantryIngredients = pantryOptions
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = MezeUiState()
    )

    init {
        viewModelScope.launch {
            val catalog = repository.loadCatalog()
            _allMezes.value = catalog.mezes
            _isLoading.value = false
        }
    }

    fun selectCategory(category: MezeCategory) {
        _selectedCategory.value = category
    }

    fun toggleQuickTag(tag: String) {
        _selectedQuickTag.value = if (_selectedQuickTag.value == tag) null else tag
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun toggleFavorite(mezeId: String) {
        _favoriteIds.value = repository.toggleFavorite(mezeId)
    }

    fun togglePantryIngredient(ingredient: String) {
        val next = _selectedPantry.value.toMutableSet()
        if (!next.add(ingredient)) next.remove(ingredient)
        _selectedPantry.value = next
    }

    fun clearPantry() {
        _selectedPantry.value = emptySet()
    }

    fun getMezeById(id: String): Meze? =
        _allMezes.value.firstOrNull { it.id == id }
}
