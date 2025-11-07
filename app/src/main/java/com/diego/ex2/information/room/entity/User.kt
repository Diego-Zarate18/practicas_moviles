package com.diego.ex2.information.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    @ColumnInfo(name = "user_name")
    val name: String,
    @ColumnInfo(name = "user_password")
    val password: String
)
