package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class SaveUserDataUseCase @Inject constructor(
    private val userRepositories: UserRepositories
) {
    suspend operator fun invoke(
        email : String,
        userName : String,
        password : String
    ){
        userRepositories.saveUserData(
            email = email,
            userName = userName,
            password = password
        )
    }
}