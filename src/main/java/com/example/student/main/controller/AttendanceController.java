package com.example.student.main.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.main.dto.AttendanceRequest;
import com.example.student.main.service.AttendanceService;
import com.example.student.main.skeleton.Attendance;

@RestController
@RequestMapping("/attendance")
@CrossOrigin(origins = "http://localhost:4200")
public class AttendanceController {

	@Autowired
	private AttendanceService attendService;
	
	@GetMapping
	public List<Attendance> getAllAttendanceList(){
		return attendService.getAllAttendance();
	}
	
	@GetMapping("/student/{studId}")
	public List<Attendance> getAttendanceByStudent(@PathVariable int studId){
		return attendService.getAttendanceByStudentId(studId);

		
	}
	
	@GetMapping("/subject/{subId}")
	public List<Attendance> getAttendanceBySubject(@PathVariable int subId){
		return attendService.getAttendanceBySubjectId(subId);
		
	}
	
	@PostMapping("/mark")
	public Attendance markAttendances(@RequestBody AttendanceRequest request) {
		return attendService.markAttendance(request.getStudentId(), request.getSubjectId(), request.isPresent());
	}
	
	@PutMapping("/{attendanceId}")
	public Attendance updateAttendanceForStudent(@PathVariable int attendanceId, @RequestBody AttendanceRequest request) throws SQLException{
		return attendService.updateAttendanceStudent(attendanceId, request);
	}
	
	@GetMapping("/page")
	public Page<Attendance> getAttendancePage(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {

	    return attendService.getAttendancePage(page, size);
	}

}
