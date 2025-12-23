package com.sample.devtrack2.core.data.repository

import com.sample.devtrack2.core.data.source.local.LocalDataSource
import com.sample.devtrack2.core.data.source.remote.RemoteDataSource
import com.sample.devtrack2.core.data.source.remote.network.ApiResponse
import com.sample.devtrack2.core.domain.model.User
import com.sample.devtrack2.core.domain.repository.IUserRepository
import com.sample.devtrack2.core.utils.DataMapper
import com.sample.devtrack2.core.utils.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: LocalDataSource
) : IUserRepository {

    override fun getUsers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getUsers().first()) {
            is ApiResponse.Success -> {
                val entities = DataMapper.mapResponsesToEntities(apiResponse.data)
                localDataSource.insertUsers(entities)
                val localData = localDataSource.getAllUsers().first()
                emit(Resource.Success(DataMapper.mapEntitiesToDomain(localData)))
            }
            is ApiResponse.Empty -> {
                val localData = localDataSource.getAllUsers().first()
                emit(Resource.Success(DataMapper.mapEntitiesToDomain(localData)))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override fun getUserDetail(username: String): Flow<Resource<User>> = flow {
        emit(Resource.Loading())
        val isFavorite = localDataSource.isFavorite(username).first()
        when (val apiResponse = remoteDataSource.getUserDetail(username).first()) {
            is ApiResponse.Success -> {
                val entity = DataMapper.mapDetailResponseToEntity(apiResponse.data, isFavorite)
                localDataSource.insertUser(entity)
                emit(Resource.Success(DataMapper.mapDetailResponseToDomain(apiResponse.data, isFavorite)))
            }
            is ApiResponse.Empty -> {
                val localData = localDataSource.getUserByUsername(username).first()
                if (localData != null) {
                    emit(Resource.Success(DataMapper.mapEntityToDomain(localData)))
                } else {
                    emit(Resource.Error("User not found"))
                }
            }
            is ApiResponse.Error -> {
                val localData = localDataSource.getUserByUsername(username).first()
                if (localData != null) {
                    emit(Resource.Success(DataMapper.mapEntityToDomain(localData)))
                } else {
                    emit(Resource.Error(apiResponse.errorMessage))
                }
            }
        }
    }

    override fun searchUsers(query: String): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.searchUsers(query).first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override fun getFavoriteUsers(): Flow<List<User>> =
        localDataSource.getFavoriteUsers().map { entities ->
            DataMapper.mapEntitiesToDomain(entities)
        }

    override fun getUserFollowers(username: String): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getUserFollowers(username).first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override fun getUserFollowing(username: String): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getUserFollowing(username).first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override suspend fun setFavoriteUser(user: User, isFavorite: Boolean) {
        val entity = DataMapper.mapDomainToEntity(user.copy(isFavorite = isFavorite))
        localDataSource.insertUser(entity)
        localDataSource.setFavoriteUser(user.login, isFavorite)
    }

    override fun isFavorite(username: String): Flow<Boolean> =
        localDataSource.isFavorite(username)

    override fun getGlobalPopularUsers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getGlobalPopularUsers().first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override fun getIndonesianDevelopers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getIndonesianDevelopers().first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }

    override fun getAndroidDevelopers(): Flow<Resource<List<User>>> = flow {
        emit(Resource.Loading())
        when (val apiResponse = remoteDataSource.getAndroidDevelopers().first()) {
            is ApiResponse.Success -> {
                val users = DataMapper.mapResponsesToDomain(apiResponse.data)
                emit(Resource.Success(users))
            }
            is ApiResponse.Empty -> {
                emit(Resource.Success(emptyList()))
            }
            is ApiResponse.Error -> {
                emit(Resource.Error(apiResponse.errorMessage))
            }
        }
    }
}
