package com.samridhi.newproject.domain

import android.util.Log
import com.samridhi.newproject.data.entity.NoteEntity
import com.samridhi.newproject.data.repositories.UserRepositories
import javax.inject.Inject

class InsertNoteDataUseCase @Inject constructor(
    private val userRepositories: UserRepositories
) {
    suspend operator fun invoke(
        title : String,
        description : String,
        userId : String
    ) {
        Log.d("90", "invoke: $title,$description,$userId")
        userRepositories.insertNoteData(
            title = title,
            description = description,
            userId = userId
        )
        Log.d("90", "invoke: $title,$description,$userId")
    }
}