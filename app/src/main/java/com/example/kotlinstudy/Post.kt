package com.example.kotlinstudy

data class Post(
    val id: String,
    val userId: String,
    val title: String,
    val body: String,
    val createdAt: String,
    val maxCount: String
)