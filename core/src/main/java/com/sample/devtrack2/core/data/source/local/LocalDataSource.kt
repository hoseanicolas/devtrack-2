package com.sample.devtrack2.core.data.source.local

import com.sample.devtrack2.core.data.source.local.entity.UserEntity
import com.sample.devtrack2.core.data.source.local.room.UserDao
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocalDataSource @Inject constructor(
    private val userDao: UserDao
) {
    fun getAllUsers(): Flow<List<UserEntity>> = userDao.getAllUsers()

    fun getFavoriteUsers(): Flow<List<UserEntity>> = userDao.getFavoriteUsers()

    fun getUserByUsername(username: String): Flow<UserEntity?> =
        userDao.getUserByUsername(username)

    suspend fun getUserById(id: Int): UserEntity? = userDao.getUserById(id)

    suspend fun insertUsers(users: List<UserEntity>) = userDao.insertUsers(users)

    suspend fun insertUser(user: UserEntity) = userDao.insertUser(user)

    suspend fun updateUser(user: UserEntity) = userDao.updateUser(user)

    suspend fun setFavoriteUser(username: String, isFavorite: Boolean) =
        userDao.updateFavoriteUser(username, isFavorite)

    fun isFavorite(username: String): Flow<Boolean> = userDao.isFavorite(username)

    suspend fun deleteNonFavoriteUsers() = userDao.deleteNonFavoriteUsers()
}
