package com.diego.ex2.information.room.Repository

import com.diego.ex2.information.room.DAO.UserDao
import com.diego.ex2.information.room.entity.User
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.conflate
import kotlinx.coroutines.flow.flowOn

class Repository @Inject constructor(private val userDao: UserDao){
    fun getAllUsers(): Flow<List<User>> = userDao.getAll()
        .flowOn(Dispatchers.IO)
        .conflate()

    suspend fun insert(user: User) = userDao.insert(user)
}