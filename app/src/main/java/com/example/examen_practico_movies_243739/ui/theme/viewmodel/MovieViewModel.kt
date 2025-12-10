package com.example.examen_practico_movies_243739.ui.theme.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_practico_movies_243739.data.model.Movie
import com.example.examen_practico_movies_243739.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies.asStateFlow()

    private val _selectedMovie = MutableStateFlow<Movie?>(null)
    val selectedMovie: StateFlow<Movie?> = _selectedMovie.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    val favorites: StateFlow<List<Movie>> = repository.getFavorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadPopularMovies()
    }

    fun loadPopularMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getPopularMovies()
                _movies.value = response.results
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchMovies(query: String) {
        if (query.isEmpty()) {
            loadPopularMovies()
            return
        }
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.searchMovies(query)
                _movies.value = response.results
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMovieDetails(movieId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val movie = repository.getMovieDetails(movieId)
                val isFav = repository.isFavorite(movieId)
                _selectedMovie.value = movie.copy(isFavorite = isFav)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            repository.toggleFavorite(movie)
            // Update selected movie if it's the current one
            if (_selectedMovie.value?.id == movie.id) {
                _selectedMovie.value = _selectedMovie.value?.copy(
                    isFavorite = !movie.isFavorite
                )
            }
        }
    }

    fun removeFromFavorites(movie: Movie) {
        viewModelScope.launch {
            repository.removeFromFavorites(movie)
        }
    }
}
