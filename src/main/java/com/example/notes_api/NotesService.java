package com.example.notes_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotesService {

    private final List<Notes> notes = new ArrayList<>();
    private long nextId = 1;

    public List<Notes> getAllNotes() {
        return notes;
    }

    public Notes getNoteById(Long id) {
        for (Notes note : notes) {
            if (note.getId().equals(id)) {
                return note;
            }
        }
        return null;
    }

    public Notes createNote(Notes newNote) {
        newNote.setId(nextId);
        nextId++;
        notes.add(newNote);
        return newNote;
    }

    public Notes updateNote(Long id, Notes updatedNote) {
        Notes existing = getNoteById(id);
        if (existing == null) {
            return null;
        }
        existing.setTitle(updatedNote.getTitle());
        existing.setContent(updatedNote.getContent());
        return existing;
    }

    public boolean deleteNote(Long id) {
        Notes existing = getNoteById(id);
        if (existing == null) {
            return false;
        }
        notes.remove(existing);
        return true;
    }
}