package com.org.school.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.org.school.model.School;
import com.org.school.repository.SchoolRepository;

@Service
public class SchoolServiceImpl implements SchoolService {
	
	private final SchoolRepository schoolRepository;
	
	SchoolServiceImpl(SchoolRepository schoolRepository)
	{
		this.schoolRepository=schoolRepository;
	}
	
	@Override
	public List<School> getAllSchool()
	{
		return schoolRepository.findAll();
	}
	
	@Override
	public School getSchoolById(Long id)
	{
		return schoolRepository.findById(id).orElseThrow();
	}
	
	public School createSchool(School school)
	{
		School sc = new School();
		sc.setSchoolName(school.getSchoolName());
		
		return schoolRepository.save(sc);
		
	}
	
	public School updateSchool(Long id,School school)
	{
		School sc = new School();
		sc.setSchoolId(id);
		sc.setSchoolName(school.getSchoolName());
		
		return schoolRepository.save(sc);
	}

}
