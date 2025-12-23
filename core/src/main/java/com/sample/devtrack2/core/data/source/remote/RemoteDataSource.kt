package com.sample.devtrack2.core.data.source.remote

import com.sample.devtrack2.core.data.source.remote.network.ApiResponse
import com.sample.devtrack2.core.data.source.remote.network.ApiService
import com.sample.devtrack2.core.data.source.remote.response.UserDetailResponse
import com.sample.devtrack2.core.data.source.remote.response.UserResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteDataSource @Inject constructor(
    private val apiService: ApiService
) {
    fun getUsers(): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.getUsers()
            if (response.isNotEmpty()) {
                emit(ApiResponse.Success(response))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getUserDetail(username: String): Flow<ApiResponse<UserDetailResponse>> = flow {
        try {
            val response = apiService.getUserDetail(username)
            emit(ApiResponse.Success(response))
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun searchUsers(query: String): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.searchUsers(query)
            if (response.items.isNotEmpty()) {
                emit(ApiResponse.Success(response.items))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getUserFollowers(username: String): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.getUserFollowers(username)
            if (response.isNotEmpty()) {
                emit(ApiResponse.Success(response))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getUserFollowing(username: String): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.getUserFollowing(username)
            if (response.isNotEmpty()) {
                emit(ApiResponse.Success(response))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getGlobalPopularUsers(): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.searchUsersWithSort(
                query = "followers:>10000",
                sort = "followers",
                order = "desc",
                perPage = 10
            )
            if (response.items.isNotEmpty()) {
                emit(ApiResponse.Success(response.items))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getIndonesianDevelopers(): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.searchUsersWithSort(
                query = "location:Indonesia",
                sort = "followers",
                order = "desc",
                perPage = 10
            )
            if (response.items.isNotEmpty()) {
                emit(ApiResponse.Success(response.items))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)

    fun getAndroidDevelopers(): Flow<ApiResponse<List<UserResponse>>> = flow {
        try {
            val response = apiService.searchUsersWithSort(
                query = "android in:bio",
                sort = "followers",
                order = "desc",
                perPage = 10
            )
            if (response.items.isNotEmpty()) {
                emit(ApiResponse.Success(response.items))
            } else {
                emit(ApiResponse.Empty)
            }
        } catch (e: Exception) {
            emit(ApiResponse.Error(e.message.toString()))
        }
    }.flowOn(Dispatchers.IO)
}
