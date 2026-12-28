package com.org.tution.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.org.tution.model.Tution;
import com.org.tution.service.TutionService;

@RestController
@RequestMapping("/tution/api")
public class TutionController {
	
	private final TutionService  tutionService;
	
	TutionController(TutionService  tutionService)
	{
		this.tutionService=tutionService;
	}
	
	
	@GetMapping("/test")
	public String test()
	{
		return "Reaching to system";
	}
	
	@PostMapping()
	public Tution create(@RequestBody Tution tution)
	{
		return tutionService.createTution(tution);
	}
	
	@GetMapping
	public List<Tution> getAll()
	{
		return tutionService.getAllTution();
	}
	
	@GetMapping("/{id}")
	public Tution getById(@PathVariable Long id)
	{
		return tutionService.getTutionById(id);
	}

}
