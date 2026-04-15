package com.example.actividadtareas

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.lang.reflect.Type

private val Context.ecoDataStore by preferencesDataStore(name = "eco_log_prefs")

class DataStoreManager(private val context: Context) {

    companion object {
        private val ECO_ACTIONS_KEY = stringPreferencesKey("eco_actions")
    }

    private val gson = Gson()

    val ecoActionsFlow: Flow<List<EcoAction>> = context.ecoDataStore.data.map { preferences ->
        val json = preferences[ECO_ACTIONS_KEY] ?: "[]"
        val type: Type = object : TypeToken<List<EcoAction>>() {}.type
        gson.fromJson(json, type) ?: emptyList()
    }

    suspend fun saveEcoAction(newAction: EcoAction) {
        context.ecoDataStore.edit { preferences ->
            val currentJson = preferences[ECO_ACTIONS_KEY] ?: "[]"
            val type: Type = object : TypeToken<List<EcoAction>>() {}.type

            val currentList: MutableList<EcoAction> =
                (gson.fromJson(currentJson, type) as? List<EcoAction>)?.toMutableList()
                    ?: mutableListOf()

            currentList.add(newAction)
            preferences[ECO_ACTIONS_KEY] = gson.toJson(currentList)
        }
    }
}