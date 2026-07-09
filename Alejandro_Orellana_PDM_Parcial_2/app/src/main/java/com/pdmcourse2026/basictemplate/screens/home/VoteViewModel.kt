package com.pdmcourse2026.basictemplate.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pdmcourse2026.basictemplate.BasicTemplateApplication
import com.pdmcourse2026.basictemplate.data.model.Question
import com.pdmcourse2026.basictemplate.data.repository.MassVoteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VoteViewModel(
    private val repository: MassVoteRepository
) : ViewModel() {

    val questions: StateFlow<List<Question>> = repository.getQuestions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _selectedOptions = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val selectedOptions: StateFlow<Map<Int, Int>> = _selectedOptions

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = repository.refreshQuestions()
            if (result.isFailure) {
                _error.value = result.exceptionOrNull()?.message ?: "Error desconocido"
            }
            _isLoading.value = false
        }
    }

    fun onOptionSelected(questionId: Int, optionId: Int) {
        _selectedOptions.value = _selectedOptions.value + (questionId to optionId)
    }

    fun submitVotes(onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            val result = repository.submitMassVote(_selectedOptions.value)
            if (result.isSuccess) {
                onSuccess()
            } else {
                _error.value = result.exceptionOrNull()?.message ?: "Error al votar"
            }
            _isLoading.value = false
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as BasicTemplateApplication
                VoteViewModel(app.appProvider.provideMassVoteRepository())
            }
        }
    }
}
