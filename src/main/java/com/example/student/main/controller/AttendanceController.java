package com.example.student.main.controller;

import java.security.Principal;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.example.student.main.repository.StudentRepository;
import com.example.student.main.repository.UserRepository;
import com.example.student.main.service.AttendanceService;
import com.example.student.main.skeleton.Attendance;
import com.example.student.main.skeleton.Students;
import com.example.student.main.user.User;

@RestController
@RequestMapping("/attendance")
@CrossOrigin(origins = "http://localhost:4200")
public class AttendanceController {

	@Autowired
	private AttendanceService attendService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private StudentRepository studentRepository;

	@GetMapping
	public List<Attendance> getAllAttendanceList() {
		return attendService.getAllAttendance();
	}

	@GetMapping("/student/{studId}")
	public List<Attendance> getAttendanceByStudent(@PathVariable int studId) {
		return attendService.getAttendanceByStudentId(studId);

	}

	@GetMapping("/subject/{subId}")
	public List<Attendance> getAttendanceBySubject(@PathVariable int subId) {
		return attendService.getAttendanceBySubjectId(subId);

	}

	@PostMapping("/attendance/mark")
	public ResponseEntity<?> markAttendances(@RequestBody AttendanceRequest request, Principal principal) {
		String loggedInUser = principal.getName();

		User user = userRepository.findByUsername(loggedInUser).orElseThrow();
		String role = user.getRole();

		if (role.equals("STUDENT")) {
			Students student = studentRepository.findByUser(user).orElseThrow();

			// Prevent student from marking attendance for others
			if (request.getStudentId() != student.getId()) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN)
						.body("You cannot mark attendance for other students");
			}
		}

		attendService.markAttendance(request.getStudentId(), request.getSubjectId(), request.isPresent());

		return ResponseEntity.ok("Attendance marked successfully");
	}

	@PutMapping("/{attendanceId}")
	public Attendance updateAttendanceForStudent(@PathVariable int attendanceId, @RequestBody AttendanceRequest request)
			throws SQLException {
		return attendService.updateAttendanceStudent(attendanceId, request);
	}

	@GetMapping("/page")
	public Page<Attendance> getAttendancePage(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		return attendService.getAttendancePage(page, size);
	}

}
