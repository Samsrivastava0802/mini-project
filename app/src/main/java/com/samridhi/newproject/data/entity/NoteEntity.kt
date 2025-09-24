package com.samridhi.newproject.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note_data")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val userId: String,
)