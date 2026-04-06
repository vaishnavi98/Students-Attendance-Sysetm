package com.example.student.main.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student.main.service.StudentService;
import com.example.student.main.skeleton.Students;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Students> getAllStudentsList() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public Students addStudent(@RequestBody Students st) {
        return studentService.addStudent(st);
    }

    @PutMapping("/{id}")
    public Students updateStudent(@PathVariable int id,
                                  @RequestBody Students st) throws SQLException {
        st.setId(id);
        return studentService.updateStudent(st);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
    }
    
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/profile")
    public String profile() {
    	return "Student Profile";
    }
	
	/*@GetMapping("/students/excel")
	public void downloadExcel(HttpServletResponse response) throws Exception {

	    response.setContentType(
	        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
	    response.setHeader(
	        "Content-Disposition", "attachment; filename=students.xlsx");

	    Workbook workbook = new XSSFWorkbook();
	    Sheet sheet = workbook.createSheet("Students");

	    Row header = sheet.createRow(0);
	    header.createCell(0).setCellValue("ID");
	    header.createCell(1).setCellValue("Name");
	    header.createCell(2).setCellValue("Age");
	    header.createCell(3).setCellValue("Present");

	    List<Students> students = studentService.getAllStudents();

	    int rowNum = 1;
	    for (Students s : students) {
	        Row row = sheet.createRow(rowNum++);
	        row.createCell(0).setCellValue(s.getId());
	        row.createCell(1).setCellValue(s.getName());
	        row.createCell(2).setCellValue(s.getAge());
	        row.createCell(3).setCellValue(s.isPresent());
	    }

	    workbook.write(response.getOutputStream());
	    workbook.close();
	}*/
}
