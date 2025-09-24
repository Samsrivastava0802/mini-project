package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class CheckUserNameAlreadyExists @Inject constructor(
    private val userRepositories: UserRepositories,
) {
    suspend operator fun invoke(userName: String) = userRepositories.isUserNameExits(userName)
}