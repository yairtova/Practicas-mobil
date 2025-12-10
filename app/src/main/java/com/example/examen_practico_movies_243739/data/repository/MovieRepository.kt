package com.example.examen_practico_movies_243739.data.repository

import com.example.examen_practico_movies_243739.data.local.MovieDao
import com.example.examen_practico_movies_243739.data.model.Movie
import com.example.examen_practico_movies_243739.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val apiService: ApiService,
    private val movieDao: MovieDao
) {
    suspend fun getPopularMovies() = apiService.getPopularMovies()

    suspend fun searchMovies(query: String) = apiService.searchMovies(query = query)

    suspend fun getMovieDetails(movieId: Int) = apiService.getMovieDetails(movieId)

    fun getFavorites(): Flow<List<Movie>> = movieDao.getAllFavorites()

    suspend fun addToFavorites(movie: Movie) = movieDao.insertFavorite(movie.copy(isFavorite = true))

    suspend fun removeFromFavorites(movie: Movie) = movieDao.deleteFavorite(movie)

    suspend fun isFavorite(movieId: Int) = movieDao.isFavorite(movieId)

    suspend fun toggleFavorite(movie: Movie) {
        if (movieDao.isFavorite(movie.id)) {
            movieDao.deleteFavoriteById(movie.id)
        } else {
            movieDao.insertFavorite(movie.copy(isFavorite = true))
        }
    }
}