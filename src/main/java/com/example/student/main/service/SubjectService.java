package com.example.student.main.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.main.repository.SubjectRepository;
import com.example.student.main.skeleton.Subjects;

@Service
public class SubjectService {
	
	@Autowired
    private SubjectRepository subjrepository;
	
	public SubjectService(SubjectRepository repository) {
        this.subjrepository = repository;
    }
	
	public Subjects addSubject(Subjects subject) throws SQLException {
		return subjrepository.save(subject);
	}
	
	public Subjects getSubjectById(int id) {
		return subjrepository.findById(id).orElse(null);
	}
	
	public void deleteSubject(Integer id) throws SQLException {
		subjrepository.deleteById(id);
	}

	public Subjects updateSubject(Subjects sub) throws SQLException {
		subjrepository.save(sub);
		return sub;
	}

	public List<Subjects> getAllSubjects() {
		return subjrepository.findAll();
	}
}
