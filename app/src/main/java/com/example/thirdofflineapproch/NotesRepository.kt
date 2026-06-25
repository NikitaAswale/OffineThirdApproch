package com.example.thirdofflineapproch


import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotesRepository @Inject constructor(
    private val notesDao: NotesDao
)
{
    fun getAllNotes() : Flow<List<Notes>> = notesDao.getAllNotes()

    suspend fun insertNotes (body: String){
        notesDao.insertNotes(
            Notes(
                body = body
            )
        )
    }

    suspend fun deleteNotes(id : Long){
        notesDao.deleteNotes(id)
    }
}