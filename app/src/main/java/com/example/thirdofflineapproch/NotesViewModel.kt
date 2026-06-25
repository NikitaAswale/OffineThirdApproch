package com.example.thirdofflineapproch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class NotesViewModel @Inject constructor(
    private val repository: NotesRepository
) : ViewModel() {

    private val _notes = MutableStateFlow<List<Notes>>(emptyList())
    val notes : StateFlow<List<Notes>> = _notes

    init {
        viewModelScope.launch {
            repository.getAllNotes().collect {
                _notes.value = it
            }
        }
    }

    fun insertNotes(body : String){
        viewModelScope.launch {
            repository.insertNotes(body)
        }
    }

    fun deleteNotes(id : Long){
        viewModelScope.launch {
            repository.deleteNotes(id)
        }
    }
}