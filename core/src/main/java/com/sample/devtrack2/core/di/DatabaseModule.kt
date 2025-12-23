package com.sample.devtrack2.core.di

import android.content.Context
import androidx.room.Room
import com.sample.devtrack2.core.data.source.local.room.UserDao
import com.sample.devtrack2.core.data.source.local.room.UserDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory
import java.nio.charset.StandardCharsets
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    init {
        // Load SQLCipher native library
        System.loadLibrary("sqlcipher")
    }

    @Singleton
    @Provides
    fun provideDatabase(@ApplicationContext context: Context): UserDatabase {
        val passphrase = "devtrack2_secure_db".toByteArray(StandardCharsets.UTF_8)
        val factory = SupportOpenHelperFactory(passphrase)
        return Room.databaseBuilder(
            context,
            UserDatabase::class.java,
            "devtrack2.db"
        )
            .fallbackToDestructiveMigration(false)
            .openHelperFactory(factory)
            .build()
    }

    @Provides
    fun provideUserDao(database: UserDatabase): UserDao = database.userDao()
}
