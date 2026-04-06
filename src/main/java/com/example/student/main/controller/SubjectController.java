package com.example.student.main.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.main.service.SubjectService;
import com.example.student.main.skeleton.Subjects;

@RestController
@RequestMapping("/subjects")
@CrossOrigin(origins = "http://localhost:4200")
public class SubjectController {
	
	@Autowired
	private SubjectService subService;
		
	@GetMapping
	public List<Subjects> getAllSubjectsList(){
		return subService.getAllSubjects();
	}
	
	@PostMapping
	public Subjects addSubject(@RequestBody Subjects sub) throws SQLException {
		return subService.addSubject(sub);
	}
	
	@PutMapping("/{id}")
	public Subjects updateSubject(@PathVariable int id, @RequestBody Subjects sub) throws SQLException
	{
		sub.setId(id);
		return subService.updateSubject(sub);
		
	}
	
    @DeleteMapping("/{id}")
    public void deleteSubject(@PathVariable int id) throws SQLException {
        subService.deleteSubject(id);
    }
}
