package com.diego.ex2.information.room.di

import android.content.Context
import androidx.room.Room
import com.diego.ex2.information.room.DAO.UserDao
import com.diego.ex2.information.room.database.Database
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Singleton
    @Provides
    fun providesUserDao(database: Database): UserDao {
      return database.userDao()
    }

    @Singleton
    @Provides
    fun providesUserDatabase(@ApplicationContext context: Context): Database {
        return Room.databaseBuilder(
            context,
            Database::class.java,
            "user_database"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }
}

