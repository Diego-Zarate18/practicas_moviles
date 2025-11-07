package com.diego.ex2.information.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.diego.ex2.information.room.DAO.UserDao
import com.diego.ex2.information.room.entity.User

@Database (entities = [User::class], version = 1, exportSchema = false)
abstract class Database: RoomDatabase() {
    abstract fun userDao(): UserDao
}