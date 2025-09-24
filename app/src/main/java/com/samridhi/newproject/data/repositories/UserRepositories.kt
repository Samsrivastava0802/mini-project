package com.samridhi.newproject.data.repositories

import com.samridhi.newproject.data.dao.NoteDao
import com.samridhi.newproject.data.dao.UserDao
import com.samridhi.newproject.data.entity.NoteEntity
import com.samridhi.newproject.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositories @Inject constructor(
    private val userDao: UserDao,
    private val noteDao: NoteDao,
) {
    suspend fun isUserNameExits(userName: String) = userDao.userNameExists(userName = userName)

    suspend fun isEmailAlreadyExits(email: String) = userDao.emailExists(email = email)

    suspend fun isLoginUserAlreadyExists(email: String) = userDao.loginUser(
        email = email
    )

    suspend fun saveUserData(email: String, userName: String, password : String) {
        val saveUserData = UserEntity(
            email = email,
            userName = userName,
            password = password
        )
        userDao.saveUserInfo(saveUserData)
    }




    fun getAllNotes(): Flow<List<NoteEntity>> = noteDao.getAllNotes()

    suspend fun insertNoteData(title: String, description: String, userId : String) {

        val newNoteData = NoteEntity(
            title = title,
            description = description,
            userId = userId
        )

        noteDao.insertNoteData(newNoteData)
    }

    suspend fun getNotesData(userId: String): List<NoteEntity> =
        noteDao.getNotesByUser(userId)
}
