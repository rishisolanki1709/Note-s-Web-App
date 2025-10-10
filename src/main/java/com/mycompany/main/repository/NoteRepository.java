package com.mycompany.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mycompany.main.entity.Note;
import com.mycompany.main.request.NoteSummary;

public interface NoteRepository extends JpaRepository<Note, Long> {
//	List<Note> findByUserId(int userId);
	List<NoteSummary> findByUserId(int userId);
}
