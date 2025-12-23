package com.sample.devtrack2.core.data.source.local.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.sample.devtrack2.core.data.source.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE is_favorite = 1")
    fun getFavoriteUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE login = :username")
    fun getUserByUsername(username: String): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Int): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("UPDATE users SET is_favorite = :isFavorite WHERE login = :username")
    suspend fun updateFavoriteUser(username: String, isFavorite: Boolean)

    @Query("SELECT EXISTS(SELECT * FROM users WHERE login = :username AND is_favorite = 1)")
    fun isFavorite(username: String): Flow<Boolean>

    @Query("DELETE FROM users WHERE is_favorite = 0")
    suspend fun deleteNonFavoriteUsers()
}
