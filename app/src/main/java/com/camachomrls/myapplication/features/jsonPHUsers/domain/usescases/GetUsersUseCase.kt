package com.camachomrls.myapplication.features.jsonPHUsers.domain.usescases

import com.camachomrls.myapplication.features.jsonPHUsers.domain.entities.Users
import com.camachomrls.myapplication.features.jsonPHUsers.domain.repositories.UsersRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor (private val repository: UsersRepository) {
    suspend operator fun invoke(): Result<List<Users>> {
        return try {
            Result.success(repository.getUsers())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}