package com.mycompany.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mycompany.main.entity.Note;
import com.mycompany.main.entity.User;
import com.mycompany.main.request.LoginRequest;
import com.mycompany.main.request.NoteSummary;
import com.mycompany.main.request.SharedNoteSummary;
import com.mycompany.main.service.NoteServices;
import com.mycompany.main.service.UserServices;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class RESTAPIController {

	@Autowired
	UserServices userServices;

	@Autowired
	NoteServices noteServices;

	// Create user account
	@PostMapping("/create-account")
	public ResponseEntity<String> createNewUser(@RequestBody User user) {
		return ResponseEntity.ok(userServices.createUser(user));
	}

	// Login user
	@PostMapping("/login")
	public ResponseEntity<String> logingUser(@RequestBody LoginRequest loginRequest, HttpSession session,
			HttpServletRequest request) {
		if (session == null) {
			session = request.getSession(true);
		}
		String result = userServices.findUserByEmail(loginRequest.getEmail(), loginRequest.getPassword(), session);
		if ("Invalid".equals(result)) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
		}
		return ResponseEntity.ok("Login successful");
	}

	// Logout
	@GetMapping("/logout")
	public ResponseEntity<String> logoutUser(HttpSession session) {
		if (session != null) {
			session.invalidate();
		}
		return ResponseEntity.ok("Logged out");
	}

	// Fetch only titles and ids
	@GetMapping("/notes/titles")
	public ResponseEntity<List<NoteSummary>> returnUserNotes(HttpSession session) {
		Integer userId = (Integer) session.getAttribute("userId");
		if (userId == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
		return ResponseEntity.ok(noteServices.getAllNotesTitle(userId));
	}

	// Fetch single note
	@GetMapping("/note/{noteId}")
	public ResponseEntity<Note> returnSingleNote(@PathVariable long noteId, HttpSession session) {
		Integer userId = (Integer) session.getAttribute("userId");
		if (userId == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
		return ResponseEntity.ok(noteServices.getNoteById(noteId, session));
	}

	// Create note
	@PostMapping("/note/create")
	public ResponseEntity<String> addNewNote(@RequestBody Note note, HttpSession session) {
		Integer userId = (Integer) session.getAttribute("userId");
		if (userId == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
		}
		return ResponseEntity.ok(noteServices.addNote(note, session));
	}

	// Delete note
	@DeleteMapping("/note/delete/{noteId}")
	public ResponseEntity<String> deleteNote(@PathVariable long noteId, HttpSession session) {
		Integer userId = (Integer) session.getAttribute("userId");
		if (userId == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
		}
		return ResponseEntity.ok(noteServices.deleteNoteById(noteId, session));
	}

	// Update note
	@PutMapping("/note/update/{noteId}")
	public ResponseEntity<String> updateNote(@PathVariable long noteId, @RequestBody Note note, HttpSession session) {
		Integer userId = (Integer) session.getAttribute("userId");
		if (userId == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not logged in");
		}
		return ResponseEntity.ok(noteServices.updateNoteById(noteId, note, session));
	}

	// Share note (should ideally be POST)
	@GetMapping("/note/share/{noteId}")
	public SharedNoteSummary returnNoteForSharing(@PathVariable("noteId") long noteId, HttpSession session) {
		try {
			if (session.getAttribute("userId") == null)
				return null;
			return noteServices.getShareableNoteById(noteId, session);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

}
