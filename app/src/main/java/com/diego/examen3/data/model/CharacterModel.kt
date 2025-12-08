package com.diego.examen3.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

data class ApiResponse(
    val results: List<CharacterEntity>
)

@Entity(tableName = "favorites")
data class CharacterEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val image: String,
    val species: String,
    val status: String
)