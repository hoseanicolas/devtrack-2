package com.sample.devtrack2.core.domain.repository

import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.utils.Resource
import kotlinx.coroutines.flow.Flow

interface IUserRepository {
    fun getUsers(): Flow<Resource<List<User>>>
    fun getUserDetail(username: String): Flow<Resource<User>>
    fun searchUsers(query: String): Flow<Resource<List<User>>>
    fun getFavoriteUsers(): Flow<List<User>>
    fun getUserFollowers(username: String): Flow<Resource<List<User>>>
    fun getUserFollowing(username: String): Flow<Resource<List<User>>>
    suspend fun setFavoriteUser(user: User, isFavorite: Boolean)
    fun isFavorite(username: String): Flow<Boolean>

    // Home categories
    fun getGlobalPopularUsers(): Flow<Resource<List<User>>>
    fun getIndonesianDevelopers(): Flow<Resource<List<User>>>
    fun getAndroidDevelopers(): Flow<Resource<List<User>>>
}
