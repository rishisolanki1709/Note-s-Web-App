package com.mycompany.main.service;

import java.util.List;

import com.mycompany.main.entity.Note;
import com.mycompany.main.request.NoteSummary;
import com.mycompany.main.request.SharedNoteSummary;

import jakarta.servlet.http.HttpSession;

public interface NoteServices {
	String addNote(Note note, HttpSession session);
	List<NoteSummary> getAllNotesTitle(int user_Id);
	Note getNoteById(long noteId, HttpSession session);
	SharedNoteSummary getShareableNoteById(long noteId, HttpSession session);
	String deleteNoteById(long noteId, HttpSession session);
	String updateNoteById(long noteId, Note note, HttpSession session);
}
