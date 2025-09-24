package com.samridhi.newproject.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.samridhi.newproject.data.dao.NoteDao
import com.samridhi.newproject.data.dao.UserDao
import com.samridhi.newproject.data.entity.NoteEntity
import com.samridhi.newproject.data.entity.UserEntity

@Database(entities = [UserEntity::class,NoteEntity::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
    abstract fun noteDao() : NoteDao
}