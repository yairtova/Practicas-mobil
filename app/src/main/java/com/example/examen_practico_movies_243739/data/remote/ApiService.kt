package com.example.examen_practico_movies_243739.data.remote

import com.example.examen_practico_movies_243739.data.model.Movie
import com.example.examen_practico_movies_243739.data.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String = "54dc76b1e8ec8e5ac31632f5fe26d9d0",
        @Query("page") page: Int = 1
    ): MovieResponse

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("api_key") apiKey: String = "54dc76b1e8ec8e5ac31632f5fe26d9d0",
        @Query("query") query: String
    ): MovieResponse

    @GET("movie/{movie_id}")
    suspend fun getMovieDetails(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String = "54dc76b1e8ec8e5ac31632f5fe26d9d0"
    ): Movie
}