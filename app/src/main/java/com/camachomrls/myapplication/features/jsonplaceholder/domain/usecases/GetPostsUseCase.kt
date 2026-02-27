package com.camachomrls.myapplication.features.jsonplaceholder.domain.usecases

import com.camachomrls.myapplication.features.jsonplaceholder.domain.entities.Posts
import com.camachomrls.myapplication.features.jsonplaceholder.domain.repositories.JsonPlaceHolderRepository

class GetPostsUseCase(private val repository: JsonPlaceHolderRepository) {
    suspend operator fun invoke(): Result<List<Posts>> {
        return try {
            val posts = repository.getPosts()

            val filteredPosts = posts.filter { it.title.isNotBlank() }

            if (filteredPosts.isEmpty()) {
                Result.failure(Exception("No se encontraron post válidos"))
            } else {
                Result.success(filteredPosts)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}