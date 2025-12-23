package com.sample.devtrack2.core.data.source.remote.network

import com.sample.devtrack2.core.data.source.remote.response.SearchUserResponse
import com.sample.devtrack2.core.data.source.remote.response.UserDetailResponse
import com.sample.devtrack2.core.data.source.remote.response.UserResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("users")
    suspend fun getUsers(
        @Query("per_page") perPage: Int = 30
    ): List<UserResponse>

    @GET("users/{username}")
    suspend fun getUserDetail(
        @Path("username") username: String
    ): UserDetailResponse

    @GET("search/users")
    suspend fun searchUsers(
        @Query("q") query: String,
        @Query("per_page") perPage: Int = 30
    ): SearchUserResponse

    @GET("search/users")
    suspend fun searchUsersWithSort(
        @Query("q") query: String,
        @Query("sort") sort: String = "followers",
        @Query("order") order: String = "desc",
        @Query("per_page") perPage: Int = 10
    ): SearchUserResponse

    @GET("users/{username}/followers")
    suspend fun getUserFollowers(
        @Path("username") username: String,
        @Query("per_page") perPage: Int = 30
    ): List<UserResponse>

    @GET("users/{username}/following")
    suspend fun getUserFollowing(
        @Path("username") username: String,
        @Query("per_page") perPage: Int = 30
    ): List<UserResponse>
}
