package com.turingalan.pokemon.ui.create

import android.R.attr.id
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController

@Composable
fun PokemonCreateScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonCreateViewModel = hiltViewModel(),
    onSave: () -> Unit,
    onCancel: () -> Unit,
    navController: NavHostController
) {
    var name by remember { mutableStateOf(TextFieldValue("")) }
    var spriteId by remember { mutableStateOf(TextFieldValue("")) }
    var artworkId by remember { mutableStateOf(TextFieldValue("")) }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Crear nuevo Pokémon", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre") }
        )

        OutlinedTextField(
            value = spriteId,
            onValueChange = { spriteId = it },
            label = { Text("Sprite name (ej. sprite_pikachu)") }
        )

        OutlinedTextField(
            value = artworkId,
            onValueChange = { artworkId = it },
            label = { Text("Artwork name (ej. artwork_pikachu") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = {
                viewModel.addPokemon(name.text, spriteId.text, artworkId.text)
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.set("refresh", true)
                onSave()
            }) {
                Text("Guardar")
            }

            OutlinedButton(onClick = onCancel) {
                Text("Cancelar")
            }
        }
    }
}