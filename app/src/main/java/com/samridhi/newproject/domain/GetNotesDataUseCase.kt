package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class GetNotesDataUseCase @Inject constructor(
    private val userRepositories: UserRepositories
) {
    suspend operator fun invoke(userId: String) = userRepositories.getNotesData(userId)
}