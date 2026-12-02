package edu.lemoyne.moviesandtv

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MovieTvRepository {

    private val api = Retrofit.Builder()
        .baseUrl("https://tjjvttownklliyuinrnt.supabase.co/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MovieTvApi::class.java)

    suspend fun getItems(): List<MovieTvItem> {
        return api.getItems()
    }
}