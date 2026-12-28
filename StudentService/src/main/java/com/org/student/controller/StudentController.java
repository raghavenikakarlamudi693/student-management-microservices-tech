package com.org.student.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.student.dto.SchoolRequestDto;
import com.org.student.dto.SchoolResponseDto;
import com.org.student.dto.StudentDetailsResponseDto;
import com.org.student.dto.TutionReponseDto;
import com.org.student.model.Student;
import com.org.student.service.StudentService;

@RequestMapping("/student/api")
@RestController
public class StudentController {
	
	private final StudentService studentService;
	
	StudentController(StudentService studentService)
	{
		this.studentService =  studentService;
	}
	
	
	@GetMapping("/test")
	public String test()
	{
		return "It's reaching";
	}
	
	@GetMapping
	public List<Student> getAll()
	{
		return studentService.getAllStudents();
	}
	
	@PostMapping()
	public Student create(@RequestBody Student student)
	{
		return studentService.createStudent(student);
	}
	
	@PutMapping("/{sId}")
	public Student update(@RequestBody Student student,@PathVariable Long sId)
	{
		return studentService.updateStudent(student,sId);
		 
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id)
	{
		return studentService.deleteStudent(id);
	}
	
	@GetMapping("/school/{schoolId}")
	public SchoolResponseDto getSchool(@PathVariable Long schoolId)
	{
		return studentService.getSchool(schoolId);
	}
	
	@PutMapping("/school/{schoolId}")
	public SchoolResponseDto updateSchool(@PathVariable Long schoolId,@RequestBody SchoolRequestDto schoolRequestDto)
	{
		return studentService.updateSchool(schoolId, schoolRequestDto);
	}
	
	@GetMapping("/tution/{tutionId}")
	public TutionReponseDto getTution(@PathVariable Long tutionId)
	{
		return studentService.getTution(tutionId);
	}
	
	@GetMapping("/{studentId}")
	public StudentDetailsResponseDto getStudentDetails(@PathVariable Long studentId)
	{
		return studentService.getStudentDetails(studentId);
	}

}
