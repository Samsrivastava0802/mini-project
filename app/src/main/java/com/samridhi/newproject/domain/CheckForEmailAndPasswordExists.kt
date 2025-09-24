package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class CheckForEmailAndPasswordExists @Inject constructor(
    private val userRepositories: UserRepositories,
) {

    suspend fun checkEmailExists(email: String) = userRepositories.isEmailAlreadyExits(email = email)

    suspend fun checkEmailAndPassword(email : String)
    = userRepositories.isLoginUserAlreadyExists(email = email)

}