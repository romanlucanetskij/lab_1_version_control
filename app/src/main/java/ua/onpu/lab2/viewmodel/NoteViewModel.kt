package ua.onpu.lab2.viewmodel

import androidx.lifecycle.ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ua.onpu.lab2.model.Note

class NoteViewModel : ViewModel() {
    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    val expandedNoteId = MutableStateFlow<Int?>(null)

    private var nextId = 1
    private val timeFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    fun addNote(text: String) {
        val noteText = text.trim()
        if (noteText.isEmpty()) return

        val note = Note(
            id = nextId++,
            text = noteText,
            timestamp = timeFormat.format(Date(System.currentTimeMillis()))
        )

        _notes.value = listOf(note) + _notes.value
    }

    fun toggleExpanded(id: Int) {
        expandedNoteId.value = if (expandedNoteId.value == id) null else id
    }

    fun deleteNote(id: Int) {
        _notes.value = _notes.value.filterNot { it.id == id }

        if (expandedNoteId.value == id) {
            expandedNoteId.value = null
        }
    }
}
