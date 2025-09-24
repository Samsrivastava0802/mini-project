package com.samridhi.newproject.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.samridhi.newproject.data.entity.UserEntity

@Dao
interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUserInfo(user: UserEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM user_data WHERE userName = :userName)")
    suspend fun userNameExists(userName: String): Int

    @Query("SELECT EXISTS(SELECT 1 FROM user_data WHERE email = :email)")
    suspend fun emailExists(email: String): Int

//    @Query("SELECT EXISTS(SELECT 1 FROM user_data WHERE email = :email AND password = :password)")
//    suspend fun loginUser(email: String, password: String): Int

    @Query("SELECT * FROM user_data WHERE email = :email")
    suspend fun loginUser(email: String): UserEntity?
}