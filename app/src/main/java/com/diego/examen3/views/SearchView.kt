package com.diego.examen3.views

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.diego.examen3.data.model.CharacterEntity
import com.diego.examen3.ui.theme.DarkBackground
import com.diego.examen3.ui.theme.GreenRick
import com.diego.examen3.viewmodel.MainViewModel
import java.util.Collections.emptyList

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchView(
    viewModel: MainViewModel,
    onCharacterClick: (CharacterEntity) -> Unit,
    onBack: () -> Unit
) {
    var searchText by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.characterList = emptyList()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Buscar", color = GreenRick, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBackground)
            )
        },
        containerColor = DarkBackground
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {

            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                    viewModel.searchCharacter(it)
                },
                placeholder = { Text("Escribe un nombre...", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = GreenRick) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GreenRick,
                    unfocusedBorderColor = Color.Gray,
                    cursorColor = GreenRick,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (viewModel.isLoading) {
                CircularProgressIndicator(color = GreenRick)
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