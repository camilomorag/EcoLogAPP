package com.example.actividadtareas

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class EcoViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStoreManager = DataStoreManager(application)

    val ecoActions: StateFlow<List<EcoAction>> = dataStoreManager.ecoActionsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun saveAction(action: EcoAction, onSuccess: () -> Unit) {
        viewModelScope.launch {
            dataStoreManager.saveEcoAction(action)
            onSuccess()
        }
    }
}