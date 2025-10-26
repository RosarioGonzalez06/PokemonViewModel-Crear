package com.turingalan.pokemon.ui.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.turingalan.pokemon.data.model.Pokemon
import com.turingalan.pokemon.data.repository.PokemonInMemoryRepository
import com.turingalan.pokemon.data.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonCreateViewModel @Inject constructor(
    private val repository: PokemonRepository
) : ViewModel() {

    fun addPokemon(name: String, spriteId: String, artworkId: String) {
        viewModelScope.launch {
            val newPokemon = Pokemon(
                id = System.currentTimeMillis(),
                name = name,
                spriteId = spriteId.toIntOrNull() ?: 0,
                artworkId = artworkId.toIntOrNull() ?: 0
            )

            if (repository is PokemonInMemoryRepository) {
                repository.addPokemon(newPokemon)
            }
        }
    }
}
