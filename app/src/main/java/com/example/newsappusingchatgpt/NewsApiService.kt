package com.example.newsappusingchatgpt

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        //https://newsapi.org/v2/top-headlines?country=us&category=business&apiKey=YOUR_API_KEY
        @Query("country") country: String,
       // @Query("category") category: String,
        @Query("apiKey") apiKey: String
    ): NewsResponse

    //part (NewsResponse) tells Retrofit what kind of object the server’s response will be converted into.
}