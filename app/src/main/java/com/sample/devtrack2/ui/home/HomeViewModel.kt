package com.sample.devtrack2.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.usecase.UserUseCase
import com.sample.devtrack2.core.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userUseCase: UserUseCase
) : ViewModel() {

    private val _globalPopularState = MutableStateFlow<CategoryState>(CategoryState.Loading)
    val globalPopularState: StateFlow<CategoryState> = _globalPopularState.asStateFlow()

    private val _indonesianDevState = MutableStateFlow<CategoryState>(CategoryState.Loading)
    val indonesianDevState: StateFlow<CategoryState> = _indonesianDevState.asStateFlow()

    private val _androidDevState = MutableStateFlow<CategoryState>(CategoryState.Loading)
    val androidDevState: StateFlow<CategoryState> = _androidDevState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private var globalJob: Job? = null
    private var indonesianJob: Job? = null
    private var androidJob: Job? = null

    init {
        loadAllCategories()
    }

    fun loadAllCategories() {
        loadGlobalPopular()
        loadIndonesianDevelopers()
        loadAndroidDevelopers()
    }

    fun refresh() {
        _isRefreshing.value = true
        loadAllCategories()
    }

    private fun loadGlobalPopular() {
        globalJob?.cancel()
        globalJob = viewModelScope.launch {
            _globalPopularState.value = CategoryState.Loading
            userUseCase.getGlobalPopularUsers().collect { result ->
                when (result) {
                    is Resource.Loading -> { /* Already set above */ }
                    is Resource.Success -> {
                        _globalPopularState.value = if (result.data.isNullOrEmpty()) {
                            CategoryState.Empty
                        } else {
                            CategoryState.Success(result.data!!)
                        }
                        checkRefreshComplete()
                    }
                    is Resource.Error -> {
                        _globalPopularState.value = CategoryState.Error(result.message ?: "Unknown error")
                        checkRefreshComplete()
                    }
                }
            }
        }
    }

    private fun loadIndonesianDevelopers() {
        indonesianJob?.cancel()
        indonesianJob = viewModelScope.launch {
            _indonesianDevState.value = CategoryState.Loading
            userUseCase.getIndonesianDevelopers().collect { result ->
                when (result) {
                    is Resource.Loading -> { /* Already set above */ }
                    is Resource.Success -> {
                        _indonesianDevState.value = if (result.data.isNullOrEmpty()) {
                            CategoryState.Empty
                        } else {
                            CategoryState.Success(result.data!!)
                        }
                        checkRefreshComplete()
                    }
                    is Resource.Error -> {
                        _indonesianDevState.value = CategoryState.Error(result.message ?: "Unknown error")
                        checkRefreshComplete()
                    }
                }
            }
        }
    }

    private fun loadAndroidDevelopers() {
        androidJob?.cancel()
        androidJob = viewModelScope.launch {
            _androidDevState.value = CategoryState.Loading
            userUseCase.getAndroidDevelopers().collect { result ->
                when (result) {
                    is Resource.Loading -> { /* Already set above */ }
                    is Resource.Success -> {
                        _androidDevState.value = if (result.data.isNullOrEmpty()) {
                            CategoryState.Empty
                        } else {
                            CategoryState.Success(result.data!!)
                        }
                        checkRefreshComplete()
                    }
                    is Resource.Error -> {
                        _androidDevState.value = CategoryState.Error(result.message ?: "Unknown error")
                        checkRefreshComplete()
                    }
                }
            }
        }
    }

    private fun checkRefreshComplete() {
        val allLoaded = _globalPopularState.value !is CategoryState.Loading &&
                _indonesianDevState.value !is CategoryState.Loading &&
                _androidDevState.value !is CategoryState.Loading
        if (allLoaded) {
            _isRefreshing.value = false
        }
    }
}

sealed class CategoryState {
    data object Loading : CategoryState()
    data object Empty : CategoryState()
    data class Success(val users: List<User>) : CategoryState()
    data class Error(val message: String) : CategoryState()
}
