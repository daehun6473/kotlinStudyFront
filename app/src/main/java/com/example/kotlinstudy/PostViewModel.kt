package com.example.kotlinstudy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts = _posts.asStateFlow()

    private val _selectedPost = MutableStateFlow<Post?>(null)
    val selectedPost = _selectedPost.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {

        viewModelScope.launch {

            try {

                _posts.value =
                    RetrofitInstance.api.getPosts()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadPostDetail(id: String) {

        viewModelScope.launch {

            try {

                _selectedPost.value =
                    RetrofitInstance.api
                        .getPostDetail(id)
                        .firstOrNull()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun moveToNextPost(){
        val currentId = selectedPost.value?.id?.toIntOrNull() ?: return
        loadPostDetail((currentId + 1).toString())
    }

    fun moveToPrevPost(){
        val currentId = selectedPost.value?.id?.toIntOrNull() ?: return
        loadPostDetail((currentId - 1).toString())
    }

}