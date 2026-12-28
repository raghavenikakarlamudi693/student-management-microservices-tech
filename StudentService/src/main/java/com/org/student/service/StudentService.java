package com.org.student.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.org.student.dto.*;
import com.org.student.dto.StudentDetailsResponseDto;
import com.org.student.model.Student;

@Service
public interface StudentService {
	
	List<Student> getAllStudents();
	
	Student createStudent(Student student);
	
	Student updateStudent(Student student,Long sId);
	
	String deleteStudent(Long id);
	
	SchoolResponseDto getSchool(Long schoolId);
	
	SchoolResponseDto updateSchool(Long schoolId,SchoolRequestDto schoolRequestDto);
	
	
	
	StudentDetailsResponseDto getStudentDetails(Long studentId);
	
	
	TutionReponseDto getTution(Long tutionId);

	
	
	
	
	
}
