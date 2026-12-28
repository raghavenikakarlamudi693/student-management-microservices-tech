package com.org.school.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.school.service.SchoolService;
import com.org.school.model.School;

@RequestMapping("/school/api")
@RestController
public class SchoolController {
	
	private final SchoolService schoolService;
	
	SchoolController(SchoolService schoolService)
	{
		this.schoolService=schoolService;
	}
	
	@GetMapping("/test")
	public String test()
	{
		return "It's reaching";
	}
	
	@GetMapping
	public List<School> get()
	{
		return schoolService.getAllSchool();
	}
	
	@GetMapping("/{id}")
	
	public School getById(@PathVariable Long id)
	{
		return schoolService.getSchoolById(id);
	}
	
	@PostMapping()
	public School create(@RequestBody School school)
	{
		return schoolService.createSchool(school);
	}
	
	@PutMapping("/{id}")
	
	public School update(@PathVariable Long id,@RequestBody School school)
	{
		return schoolService.updateSchool(id, school);
	}
	
	

}
