package edu.lemoyne.moviesandtv

import retrofit2.http.GET
import retrofit2.http.Headers

interface MovieTvApi {

    @Headers(
        "apikey: sb_publishable_GxVrVDGssV2vaadLmDW9sw_jCUkp1nr"
    )
    @GET("rest/v1/titles?select=*")
    suspend fun getItems(): List<MovieTvItem>
}