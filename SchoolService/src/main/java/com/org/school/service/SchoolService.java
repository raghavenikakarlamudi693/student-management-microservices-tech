package com.org.school.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.org.school.model.School;

@Service
public interface SchoolService {
	
	List<School> getAllSchool();
	
	School getSchoolById(Long id);
	
	School createSchool(School school);
	
	School updateSchool(Long id,School school);

}
