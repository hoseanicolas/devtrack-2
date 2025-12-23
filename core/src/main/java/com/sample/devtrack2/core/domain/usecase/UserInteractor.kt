package com.sample.devtrack2.core.domain.usecase

import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.repository.IUserRepository
import com.sample.devtrack2.core.utils.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserInteractor @Inject constructor(
    private val userRepository: IUserRepository
) : UserUseCase {

    override fun getUsers(): Flow<Resource<List<User>>> =
        userRepository.getUsers()

    override fun getUserDetail(username: String): Flow<Resource<User>> =
        userRepository.getUserDetail(username)

    override fun searchUsers(query: String): Flow<Resource<List<User>>> =
        userRepository.searchUsers(query)

    override fun getFavoriteUsers(): Flow<List<User>> =
        userRepository.getFavoriteUsers()

    override fun getUserFollowers(username: String): Flow<Resource<List<User>>> =
        userRepository.getUserFollowers(username)

    override fun getUserFollowing(username: String): Flow<Resource<List<User>>> =
        userRepository.getUserFollowing(username)

    override suspend fun setFavoriteUser(user: User, isFavorite: Boolean) =
        userRepository.setFavoriteUser(user, isFavorite)

    override fun isFavorite(username: String): Flow<Boolean> =
        userRepository.isFavorite(username)

    override fun getGlobalPopularUsers(): Flow<Resource<List<User>>> =
        userRepository.getGlobalPopularUsers()

    override fun getIndonesianDevelopers(): Flow<Resource<List<User>>> =
        userRepository.getIndonesianDevelopers()

    override fun getAndroidDevelopers(): Flow<Resource<List<User>>> =
        userRepository.getAndroidDevelopers()
}
