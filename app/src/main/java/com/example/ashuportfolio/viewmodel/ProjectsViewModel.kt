package com.example.ashuportfolio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ashuportfolio.data.GithubRepo
import com.example.ashuportfolio.data.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class ProjectsUiState {
    object Loading : ProjectsUiState()
    data class Success(val repos: List<GithubRepo>) : ProjectsUiState()
    data class Error(val message: String) : ProjectsUiState()
}

class ProjectsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ProjectsUiState>(ProjectsUiState.Loading)
    val uiState: StateFlow<ProjectsUiState> = _uiState

    init {
        fetchRepositories("ashu-meena2420")
    }

    fun fetchRepositories(username: String) {
        viewModelScope.launch {
            _uiState.value = ProjectsUiState.Loading
            try {
                val repos = RetrofitClient.instance.getRepositories(username)
                // Filter out forks or empty projects if necessary
                _uiState.value = ProjectsUiState.Success(repos.filter { !it.name.contains("fork") })
            } catch (e: Exception) {
                // If API fails, we could provide fallback hardcoded data
                _uiState.value = ProjectsUiState.Error(e.message ?: "Unknown error occurred")
            }
        }
    }
}
