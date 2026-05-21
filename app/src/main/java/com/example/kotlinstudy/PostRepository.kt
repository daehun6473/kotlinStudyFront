package com.example.kotlinstudy

class PostRepository {

    private val api = RetrofitInstance.api

    suspend fun getPosts(): List<Post> {
        return api.getPosts()
    }

    suspend fun getPostDetail(id: String): Post? {
        return api.getPostDetail(id).firstOrNull()
    }
}