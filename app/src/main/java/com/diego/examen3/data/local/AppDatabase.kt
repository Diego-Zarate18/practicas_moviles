package com.diego.examen3.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.diego.examen3.data.model.CharacterEntity

@Database(entities = [CharacterEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): CharacterDao
}