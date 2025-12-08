package com.diego.examen3.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.diego.examen3.data.model.CharacterEntity
import com.diego.examen3.ui.theme.CardBackground
import com.diego.examen3.ui.theme.DarkBackground
import com.diego.examen3.ui.theme.GreenRick
import com.diego.examen3.viewmodel.MainViewModel



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(
    viewModel: MainViewModel,
    onCharacterClick: (CharacterEntity) -> Unit,
    onFavoritesClick: () -> Unit,
    onSearchClick: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadAllCharacters()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Rick & Morty", color = GreenRick, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = DarkBackground),
                actions = {
                    IconButton(onClick = onSearchClick) {
                        Icon(Icons.Default.Search, contentDescription = "Buscar", tint = GreenRick)
                    }
                    IconButton(onClick = onFavoritesClick) {
                        Icon(Icons.Default.Star, contentDescription = "Favoritos", tint = GreenRick)
                    }
                }
            )
        },
        containerColor = DarkBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (viewModel.isLoading) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = GreenRick)
                }
            } else {
                LazyColumn {
                    items(viewModel.characterList) { character ->
                        CharacterCard(character, onCharacterClick)
                    }
                }
            }
        }
    }
}

@Composable
fun CharacterCard(character: CharacterEntity, onClick: (CharacterEntity) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
            .clickable { onClick(character) },
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = character.image,
                contentDescription = null,
                modifier = Modifier.size(100.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = character.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).background(
                        if (character.status == "Alive") GreenRick else Color.Red, CircleShape
                    ))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "${character.status} - ${character.species}", color = Color.LightGray)
                }
            }
        }
    }
}