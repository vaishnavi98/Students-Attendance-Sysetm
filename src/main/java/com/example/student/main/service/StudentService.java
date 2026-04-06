package com.example.student.main.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student.main.repository.StudentRepository;
import com.example.student.main.skeleton.Students;

@Service
public class StudentService {

	@Autowired
    private StudentRepository studrepository;
	
	private List<Students> students = new ArrayList<>();
	
	
	public Students addStudent(Students student) {
		return studrepository.save(student);
	}
	
	public Students updateStudent(Students s) {
		return studrepository.save(s);
	}
	public void deleteStudent(int id) {
		studrepository.deleteById(id);
	}
	
	public Students getStudentById(int id) {
		return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
	}
	
	public List<Students> getAllStudents() {
		return studrepository.findAll();
	}

	/*private List<Students> students = new ArrayList<>();

	public List<Students> getStudents() {
		return students;
	}

	public Students addStudents(Students student) {
		return studrepository.insertData(student);
		//students.add(student);
		//return student;
	}

	public Students getStudentById(int id) {
		return students.stream().filter(s -> s.getId() == id).findFirst().orElse(null);

	}

	public Students updateStudent(int id, String updatedName) {
		for (Students s : students) {
			if (s.getId() == id) {
				s.setName(updatedName);
				return s;
			} else {
				System.out.println("Not found");
			}

		}
		return null;
	}

	public boolean deleteStudent(int id) {
		return students.removeIf(s -> s.getId() == id);
	}
	
	public StudentService(StudentRepositoryClassic repository) {
        this.studrepository = repository;
    }
	
	public void deleteStudent(Integer id) throws SQLException {
	    studrepository.deleteById(id);
	}

	public Students updateStudent(Students student) throws SQLException {
	    studrepository.update(student);
		return student;
	}

    public Students addStudent(Students student) {
        studrepository.insertData(student);
        System.out.println("<<<<< Service called");
        return student;
    }

    public List<Students> getAllStudents() {
        return studrepository.displayData();
    }*/
}
