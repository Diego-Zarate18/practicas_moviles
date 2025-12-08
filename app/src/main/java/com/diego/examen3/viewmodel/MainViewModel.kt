package com.diego.examen3.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diego.examen3.data.local.CharacterDao
import com.diego.examen3.data.model.CharacterEntity
import com.diego.examen3.data.network.RetrofitClient
import kotlinx.coroutines.launch
import java.util.Collections.emptyList

class MainViewModel(private val dao: CharacterDao) : ViewModel() {

    var characterList by mutableStateOf<List<CharacterEntity>>(emptyList())
    var isLoading by mutableStateOf(false)

    val favoritesFlow = dao.getAllFavorites()

    init {
        loadAllCharacters()
    }

    fun loadAllCharacters() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.api.getAllCharacters()
                characterList = response.results
            } catch (e: Exception) {
                characterList = emptyList()
            } finally {
                isLoading = false
            }
        }
    }

    fun searchCharacter(query: String) {
        viewModelScope.launch {
            if (query.isEmpty()) {
                loadAllCharacters()
                return@launch
            }

            isLoading = true
            try {
                val response = RetrofitClient.api.searchCharacters(query)
                characterList = response.results
            } catch (e: Exception) {
                characterList = emptyList()
            } finally {
                isLoading = false
            }
        }
    }

    fun toggleFavorite(character: CharacterEntity) {
        viewModelScope.launch {
            if (dao.isFavorite(character.id)) {
                dao.delete(character)
            } else {
                dao.insert(character)
            }
        }
    }

    suspend fun isFavorite(id: Int): Boolean {
        return dao.isFavorite(id)
    }
}