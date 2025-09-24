package com.samridhi.newproject.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_data")
data class UserEntity(
    @PrimaryKey val email : String,
    val userName : String,
    val password : String,
    )
