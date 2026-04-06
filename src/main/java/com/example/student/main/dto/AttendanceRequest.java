package com.example.student.main.dto;

import jakarta.validation.constraints.NotNull;

public class AttendanceRequest {

	@NotNull
	private int attendanceId;
	@NotNull
	private int studentId;
	@NotNull
	private int subjectId;
	private boolean present;
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public int getSubjectId() {
		return subjectId;
	}
	public void setSubjectId(int subjectId) {
		this.subjectId = subjectId;
	}
	public boolean isPresent() {
		return present;
	}
	public void setPresent(boolean present) {
		this.present = present;
	}
	public int getAttendanceId() {
		return attendanceId;
	}
	public void setAttendanceId(int attendanceId) {
		this.attendanceId = attendanceId;
	}
	
}
