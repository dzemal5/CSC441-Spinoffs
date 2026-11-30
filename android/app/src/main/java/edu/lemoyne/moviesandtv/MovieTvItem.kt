package edu.lemoyne.moviesandtv

data class MovieTvItem(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val media_type: String,
    val release_year: Int,
    val image_url: String,
    val created_at: String
)