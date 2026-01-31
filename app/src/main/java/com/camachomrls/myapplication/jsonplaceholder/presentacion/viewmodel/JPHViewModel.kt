package com.camachomrls.myapplication.jsonplaceholder.presentacion.viewmodel

import androidx.lifecycle.ViewModel
import com.camachomrls.myapplication.jsonplaceholder.domain.entities.Posts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class JPHViewModel() : ViewModel() {
    private val _posts = MutableStateFlow<List<Posts>>(emptyList())
    val posts = _posts.asStateFlow()

    init {
        loadPosts()
    }

    private fun loadPosts(){

    }
}