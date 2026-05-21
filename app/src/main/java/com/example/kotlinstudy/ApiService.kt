package com.example.kotlinstudy

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("list")
    suspend fun getPosts(
        @Query("id") id: String = ""
    ): List<Post>

    @GET("list")
    suspend fun getPostDetail(
        @Query("id") id: String
    ): List<Post>
}