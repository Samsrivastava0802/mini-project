package com.samridhi.newproject.domain

import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class GetAllNotesUseCase @Inject constructor(
    private val userRepositories: UserRepositories,
) {
    operator fun invoke() = userRepositories.getAllNotes()
}