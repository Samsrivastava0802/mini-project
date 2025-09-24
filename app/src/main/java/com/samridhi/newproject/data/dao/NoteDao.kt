package com.samridhi.newproject.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.samridhi.newproject.data.entity.NoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {

    @Query("SELECT * FROM note_data")
    fun getAllNotes(): Flow<List<NoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNoteData(noteData: NoteEntity)

    @Query("SELECT * FROM note_data WHERE userId = :userId")
    suspend fun getNotesByUser(userId: String): List<NoteEntity>
}