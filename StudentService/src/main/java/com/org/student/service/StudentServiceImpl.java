package com.org.student.service;

import java.util.*;



import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.org.student.client.SchoolClient;
import com.org.student.client.TutionClient;
import com.org.student.dto.SchoolRequestDto;
import com.org.student.dto.SchoolResponseDto;
import com.org.student.dto.StudentDetailsResponseDto;
import com.org.student.dto.TutionReponseDto;
import com.org.student.model.Student;
import com.org.student.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	
	
	
	private final StudentRepository studentRepository;
	
	private final RestTemplate restTemplate;
	
	private final SchoolClient schoolClient;
	
	private final TutionClient tutionClient;
	
	
	
	StudentServiceImpl(StudentRepository studentRepository,RestTemplate restTemplate,SchoolClient schoolClient, TutionClient tutionClient)
	{
		this.studentRepository = studentRepository;
		this.restTemplate=restTemplate;
		this.schoolClient = schoolClient;
		this.tutionClient=tutionClient;
	}
	
	
	public List<Student> getAllStudents()
	{
		List<Student> list = new ArrayList<>();
		
		System.out.println(list.size());
		
		
		return studentRepository.findAll();
	}
	
	
	@Override
	public Student createStudent(Student student)
	{
		Student s1 = new Student();
		s1.setsId(student.getsId());
		s1.setsAge(student.getsAge());
		s1.setsGender(student.getsGender());
		s1.setsName(student.getsName());
		s1.setSchoolId(student.getSchoolId());
		s1.setTutionId(student.getTutionId());
		
		studentRepository.save(s1);
		return s1;
	}
	
	public Student updateStudent(Student student,Long sId)
	{
		Student s1 = studentRepository.findById(sId).orElseThrow();
		
		s1.setTutionId(student.getTutionId());
		s1.setsGender(student.getsGender());
		s1.setSchoolId(student.getSchoolId());
		s1.setsAge(student.getsAge());
		s1.setsName(student.getsName());
	
		studentRepository.save(s1);
		return s1;
		
	}
	
	@Override
	public String deleteStudent(Long id)
	{
		studentRepository.findById(id).orElseThrow();
		studentRepository.deleteById(id);
		return "Student deleted succesfully with Id "+id;
	}
	
	public SchoolResponseDto getSchool(Long schoolId)
	{
		return schoolClient.getSchool(schoolId);
	}
	
	public SchoolResponseDto updateSchool(Long schoolId,SchoolRequestDto schoolRequestDto)
	{
		
		/*SchoolResponseDto school = getSchool(schoolId);
		school.setSchoolId(schoolId);
		school.setSchoolName(schoolRequestDto.getSchoolName());*/
		
		return schoolClient.updateSchool(schoolId, schoolRequestDto);
	}
	
	public TutionReponseDto getTution(Long tutionId)
	{
		return tutionClient.getTution(tutionId);
	}
	
	
	public StudentDetailsResponseDto getStudentDetails(Long studentId)
	{
		//1.get student from Student DB
		Student student = studentRepository.findById(studentId).orElseThrow();
		
		//2.Get school Id from student
		Long schoolId = student.getSchoolId();
		
		//get Tution Id from Tution
		
		Long tutionId =  student.getTutionId();
		
		//3. call School service 
		
		SchoolResponseDto school = getSchool(schoolId);
		
		//call Tution Service
		
		TutionReponseDto tution = getTution(tutionId);
		
		//4 create combined response
		StudentDetailsResponseDto response = new StudentDetailsResponseDto();
		
		response.setId(student.getsId());
		response.setsName(student.getsName());
		response.setsAge(student.getsAge());
		response.setsGender(student.getsGender());
		response.setSchoolId(student.getSchoolId());
		response.setSchool(school);
		response.setTutionId(tutionId);
		response.setTution(tution);
		
		
		return response;
		
	}
	
	

}
