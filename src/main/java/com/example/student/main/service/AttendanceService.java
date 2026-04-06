package com.example.student.main.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.student.main.dto.AttendanceRequest;
import com.example.student.main.repository.AttendanceRepository;
import com.example.student.main.repository.StudentRepository;
import com.example.student.main.repository.SubjectRepository;
import com.example.student.main.skeleton.Attendance;
import com.example.student.main.skeleton.Students;
import com.example.student.main.skeleton.Subjects;

@Service
public class AttendanceService {
	
	@Autowired
	private AttendanceRepository attendrepository;
	
	@Autowired
	private StudentRepository studrepository;
	
	@Autowired
	private SubjectRepository subjectrepository;
		
	public Attendance markAttendance(int studId, int subId, boolean present) {
		
		Students student = studrepository.findById(studId).orElseThrow(() -> new RuntimeException("Student not found"));
		Subjects subject = subjectrepository.findById(subId).orElseThrow(() -> new RuntimeException("Subject not found"));;
		
		Attendance att = new Attendance();
		att.setStudents(student);
		att.setSubject(subject);
		att.setPresent(present);
		att.setDatetime(LocalDateTime.now());
		
		return attendrepository.save(att);
		
	}
	
	public List<Attendance> getAllAttendance() {
		return attendrepository.findAll();
	}

	public List<Attendance> getAttendanceByStudentId(int studId) {
		return attendrepository.findByStudentsId(studId);
	}

	public List<Attendance> getAttendanceBySubjectId(int subId) {
		return attendrepository.findBySubjectId(subId);
	}
	
	public Attendance updateAttendanceStudent(int attendanceId, AttendanceRequest request) {
		Attendance att = attendrepository.findById(attendanceId).orElseThrow(() -> new RuntimeException("Attendance Id not found"));
		att.setPresent(request.isPresent());
		return attendrepository.save(att);
	}
	
	public Page<Attendance> getAttendancePage(int page, int size) {
	    PageRequest pageable = PageRequest.of(page, size);
	    return attendrepository.findAll(pageable);
	}


}
