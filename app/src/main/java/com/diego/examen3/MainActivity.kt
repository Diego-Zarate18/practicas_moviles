package com.diego.examen3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.diego.examen3.data.local.AppDatabase
import com.diego.examen3.navigation.NavManager
import com.diego.examen3.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "ricky-morty-db"
        ).build()

        val viewModel = MainViewModel(db.dao())

        setContent {
            NavManager(viewModel = viewModel)
        }
    }
}