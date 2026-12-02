package edu.lemoyne.moviesandtv

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MovieTvViewModel : ViewModel() {

    private val repository = MovieTvRepository()

    val items = mutableStateOf<List<MovieTvItem>>(emptyList())
    val error = mutableStateOf<String?>(null)

    fun refresh() {
        viewModelScope.launch {
            try {
                error.value = null
                items.value = repository.getItems()
            } catch (e: Exception) {
                items.value = emptyList()
                error.value = "Failed to load items"
            }
        }
    }
}