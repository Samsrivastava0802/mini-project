package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class CheckEmailAlreadyExists @Inject constructor(
    private val userRepositories: UserRepositories
) {
    suspend  operator fun invoke(email : String) = userRepositories.isEmailAlreadyExits(email)
}