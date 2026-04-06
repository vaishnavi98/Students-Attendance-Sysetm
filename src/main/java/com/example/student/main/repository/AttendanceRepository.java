package com.example.student.main.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student.main.skeleton.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Integer>{
	
	List<Attendance> findByStudentsId(Integer studentId);
	List<Attendance> findBySubjectId(Integer subjectId);
	Page<Attendance> findAll(Pageable pageable);

}
