package com.sample.devtrack2.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.usecase.UserUseCase
import com.sample.devtrack2.core.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val userUseCase: UserUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()

    private var currentUser: User? = null

    fun getUserDetail(username: String) {
        viewModelScope.launch {
            userUseCase.getUserDetail(username).collect { result ->
                _uiState.value = when (result) {
                    is Resource.Loading -> DetailUiState.Loading
                    is Resource.Success -> {
                        result.data?.let { user ->
                            currentUser = user
                            checkFavoriteStatus(username)
                            DetailUiState.Success(user)
                        } ?: DetailUiState.Error("User not found")
                    }
                    is Resource.Error -> DetailUiState.Error(result.message ?: "Unknown error")
                }
            }
        }
    }

    private fun checkFavoriteStatus(username: String) {
        viewModelScope.launch {
            userUseCase.isFavorite(username).collect { isFav ->
                _isFavorite.value = isFav
            }
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            currentUser?.let { user ->
                val newFavoriteStatus = !_isFavorite.value
                userUseCase.setFavoriteUser(user, newFavoriteStatus)
                _isFavorite.value = newFavoriteStatus
            }
        }
    }

    fun getFollowers(username: String) = userUseCase.getUserFollowers(username)

    fun getFollowing(username: String) = userUseCase.getUserFollowing(username)
}

sealed class DetailUiState {
    data object Loading : DetailUiState()
    data class Success(val user: User) : DetailUiState()
    data class Error(val message: String) : DetailUiState()
}
