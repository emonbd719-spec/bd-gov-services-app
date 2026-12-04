package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FavoritesRepository
import com.example.data.GovService
import com.example.data.ServiceCatalog
import com.example.data.ServiceCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DirectoryUiState(
  val searchQuery: String = "",
  val selectedCategory: ServiceCategory = ServiceCategory.ALL,
  val favoriteIds: Set<String> = emptySet(),
  val filteredServices: List<GovService> = ServiceCatalog.services,
  val totalCount: Int = ServiceCatalog.services.size,
  val categoryCounts: Map<ServiceCategory, Int> = emptyMap()
)

class DirectoryViewModel(application: Application) : AndroidViewModel(application) {

  private val favoritesRepository = FavoritesRepository(application.applicationContext)

  private val searchQuery = MutableStateFlow("")
  private val selectedCategory = MutableStateFlow(ServiceCategory.ALL)

  val uiState: StateFlow<DirectoryUiState> =
    combine(
      searchQuery,
      selectedCategory,
      favoritesRepository.favoriteIds
    ) { query, category, favorites ->
      val trimmedQuery = query.trim()

      val baseByCategory = when (category) {
        ServiceCategory.ALL -> ServiceCatalog.services
        ServiceCategory.FAVORITES -> ServiceCatalog.services.filter { favorites.contains(it.id) }
        else -> ServiceCatalog.services.filter { it.category == category }
      }

      val filtered = if (trimmedQuery.isEmpty()) {
        baseByCategory
      } else {
        val tokens = trimmedQuery.lowercase().split(Regex("\\s+")).filter { it.isNotBlank() }
        baseByCategory.filter { service ->
          val haystack = buildString {
            append(service.titleBn)
            append(' ')
            append(service.descriptionBn)
            append(' ')
            append(service.domainDisplay)
            append(' ')
            append(service.category.labelBn)
            append(' ')
            append(service.type.labelBn)
            append(' ')
            append(service.searchKeywords)
          }.lowercase()
          tokens.all { token -> haystack.contains(token) }
        }
      }

      val counts = buildMap {
        put(ServiceCategory.ALL, ServiceCatalog.services.size)
        put(ServiceCategory.FAVORITES, favorites.size)
        ServiceCategory.entries.forEach { cat ->
          if (cat != ServiceCategory.ALL && cat != ServiceCategory.FAVORITES) {
            put(cat, ServiceCatalog.services.count { it.category == cat })
          }
        }
      }

      DirectoryUiState(
        searchQuery = query,
        selectedCategory = category,
        favoriteIds = favorites,
        filteredServices = filtered,
        totalCount = ServiceCatalog.services.size,
        categoryCounts = counts
      )
    }.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = DirectoryUiState(
        categoryCounts = buildMap {
          put(ServiceCategory.ALL, ServiceCatalog.services.size)
          put(ServiceCategory.FAVORITES, 0)
          ServiceCategory.entries.forEach { cat ->
            if (cat != ServiceCategory.ALL && cat != ServiceCategory.FAVORITES) {
              put(cat, ServiceCatalog.services.count { it.category == cat })
            }
          }
        }
      )
    )

  fun onSearchQueryChanged(newQuery: String) {
    searchQuery.value = newQuery
  }

  fun onCategorySelected(category: ServiceCategory) {
    selectedCategory.value = category
  }

  fun onToggleFavorite(serviceId: String) {
    viewModelScope.launch {
      favoritesRepository.toggleFavorite(serviceId)
    }
  }
}
