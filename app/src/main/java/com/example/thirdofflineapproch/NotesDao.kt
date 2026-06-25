package com.example.thirdofflineapproch

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NotesDao{

    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes() : Flow<List<Notes>>

    @Insert()
    suspend fun insertNotes(body: Notes)

    @Query("DELETE FROM notes WHERE id = :notesId")
    suspend fun deleteNotes(notesId : Long)
}