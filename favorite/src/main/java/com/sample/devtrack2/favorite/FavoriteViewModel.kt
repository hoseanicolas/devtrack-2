package com.sample.devtrack2.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.usecase.UserUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

class FavoriteViewModel @Inject constructor(
    userUseCase: UserUseCase
) : ViewModel() {

    val favoriteUsers: StateFlow<List<User>> = userUseCase.getFavoriteUsers()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
