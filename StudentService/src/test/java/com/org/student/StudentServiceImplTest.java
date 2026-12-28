package com.org.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.*;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.org.student.model.Student;
import com.org.student.repository.StudentRepository;
import com.org.student.service.StudentService;
import com.org.student.service.StudentServiceImpl;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {
	
	@Mock
	StudentRepository studentRepository;
	
	@InjectMocks
	StudentServiceImpl studentServiceImpl;
	
	@Test
	void testCreateStudent()
	{
		Student student = new Student();
		
		student.setsAge(25);
		student.setsName("Pooji");
		student.setsGender("Female");
		student.setsId(25L);
		student.setSchoolId(101L);
		student.setTutionId(1001L);
		
		Student result = studentServiceImpl.createStudent(student);
		
		verify(studentRepository).save(result);
		
		assertEquals("Pooji",student.getsName());
		
		
		
	}
	
	@Test
	void testUpdateStudent()
	{
		Student student = new Student();
		
		Student existingStudent = new Student();
		
		existingStudent.setsId(100L);
		existingStudent.setsName("Old name");
		
		
		student.setsName("Pooji");
		student.setsGender("Female");
		//student.setsId(12L);
		student.setSchoolId(101L);
		student.setTutionId(1001L);
		
		
		
		when(studentRepository.findById(12L))
        .thenReturn(Optional.of(existingStudent));
		
		Student result = studentServiceImpl.updateStudent(student, 12L);
		
		verify(studentRepository).save(result);
		
		assertEquals("Female", result.getsGender());
	}
	
	@Test
	void testGetAllStudent()
	{
		List<Student> students = new ArrayList<>();
		
		/*students.add(new Student());
		students.add(new Student());*/
		students.add(new Student());
		
		when(studentRepository.findAll()).thenReturn(students);
		
		List<Student> list= studentServiceImpl.getAllStudents();
		
		assertEquals(1,list.size());
		
		
		verify(studentRepository).findAll();
		
		
		}

}
