package com.mycompany.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mycompany.main.entity.Note;
import com.mycompany.main.repository.NoteRepository;
import com.mycompany.main.request.NoteSummary;
import com.mycompany.main.request.SharedNoteSummary;

import jakarta.servlet.http.HttpSession;

@Service
public class NoteServicesImp implements NoteServices {

	@Autowired
	private NoteRepository noteRepository;

	@Override
	public String addNote(Note note, HttpSession session) {
		try {
			note.setUserId((int) session.getAttribute("userId"));
			noteRepository.save(note);
			return "success";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}
	}

	@Override
	public List<NoteSummary> getAllNotesTitle(int user_Id) {
		try {
			return noteRepository.findByUserId(user_Id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public Note getNoteById(long noteId, HttpSession session) {
		try {
			Optional<Note> note = noteRepository.findById(noteId);
			if(note.isPresent() && note.get().getUserId() == (int)session.getAttribute("userId"))
			
				return note.get();
			else
				return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public SharedNoteSummary getShareableNoteById(long noteId, HttpSession session) {
		try {
			Note note = noteRepository.findById(noteId).isPresent() ? noteRepository.findById(noteId).get() : null;
			if (note.getAccessType().equals("PUBLIC") && (int) session.getAttribute("userId") == note.getUserId()) {
				SharedNoteSummary sharedNoteSummary = new SharedNoteSummary();
				sharedNoteSummary.setContent(note.getContent());
				sharedNoteSummary.setTitle(note.getTitle());
				return sharedNoteSummary;
			}
			else
				return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public String deleteNoteById(long noteId, HttpSession session) {
		try {
			Optional<Note> opNote = noteRepository.findById(noteId);
			if (opNote.isPresent())
				if ((int) session.getAttribute("userId") == opNote.get().getUserId()) {
					noteRepository.deleteById(noteId);
					return "success";
				} else
					return "failure";
			else
				return "failure";

		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}
	}

	@Override
	public String updateNoteById(long noteId, Note updatedNote, HttpSession session) {
		try {
			Note note = noteRepository.findById(noteId).get();
			note.setTitle(updatedNote.getTitle());
			note.setAccessType(updatedNote.getAccessType());
			note.setContent(updatedNote.getContent());
			noteRepository.save(note);
			return "success";
		} catch (Exception e) {
			e.printStackTrace();
			return "fail";
		}
	}

}
