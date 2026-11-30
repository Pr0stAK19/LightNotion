package com.example.myapplication.repository

import com.example.myapplication.data.Note
import com.example.myapplication.data.NoteDao
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes: Flow<List<Note>> = noteDao.getAllNotes()
    suspend fun insert(note: Note): Long = noteDao.insertNote(note)
    suspend fun update(note: Note) = noteDao.updateNote(note)
    suspend fun delete(note: Note) = noteDao.deleteNote(note)
    suspend fun setPinned(id: Long, pinned: Boolean) = noteDao.setPinned(id, pinned)
}