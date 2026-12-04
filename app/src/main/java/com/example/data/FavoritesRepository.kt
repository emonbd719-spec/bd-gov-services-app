package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "bd_services_prefs")

class FavoritesRepository(private val context: Context) {

  private val favoritesKey = stringSetPreferencesKey("favorite_service_ids")

  val favoriteIds: Flow<Set<String>> =
    context.dataStore.data.map { preferences -> preferences[favoritesKey] ?: emptySet() }

  suspend fun toggleFavorite(serviceId: String) {
    context.dataStore.edit { preferences ->
      val current = preferences[favoritesKey]?.toMutableSet() ?: mutableSetOf()
      if (current.contains(serviceId)) {
        current.remove(serviceId)
      } else {
        current.add(serviceId)
      }
      preferences[favoritesKey] = current
    }
  }
}
