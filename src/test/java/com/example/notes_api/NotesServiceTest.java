package com.example.notes_api;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NotesServiceTest {

    private NotesService notesService;

    @BeforeEach
    void setUp() {
        notesService = new NotesService();
    }

    @Test
    void createNote_assignsIdAndStoresNote() {
        Notes note = new Notes(null, "Grocery List", "Milk, eggs, basmati rice");

        Notes created = notesService.createNote(note);

        assertNotNull(created.getId());
        assertEquals("Grocery List", created.getTitle());
        assertEquals("Milk, eggs, basmati rice", created.getContent());
        assertEquals(1, notesService.getAllNotes().size());
    }

    @Test
    void getNoteById_returnsNullWhenNotFound() {
        Notes result = notesService.getNoteById(999L);

        assertNull(result);
    }

    @Test
    void updateNote_updatesExistingNote() {
        Notes created = notesService.createNote(new Notes(null, "Draft", "Old text"));

        Notes updated = notesService.updateNote(created.getId(), new Notes(null, "Final", "New text"));

        assertNotNull(updated);
        assertEquals("Final", updated.getTitle());
        assertEquals("New text", updated.getContent());
    }

    @Test
    void deleteNote_removesNoteAndReturnsTrue() {
        Notes created = notesService.createNote(new Notes(null, "Temp", "Delete me"));

        boolean deleted = notesService.deleteNote(created.getId());
        List<Notes> remaining = notesService.getAllNotes();

        assertTrue(deleted);
        assertTrue(remaining.isEmpty());
    }
}