package com.example.student.main.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teaching")
public class TeacherController {
	
	@PreAuthorize("hasRole('TEACHER')")
	@GetMapping("/dashboard")
	public String dashboard() {
		return "Teacher Dashboard";
	}
	
}
