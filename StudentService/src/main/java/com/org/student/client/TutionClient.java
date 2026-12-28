package com.org.student.client;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.org.student.dto.TutionReponseDto;

@FeignClient(name="tution-service")
public interface TutionClient 
{
	
	@GetMapping("tution/api/{tutionId}")
	TutionReponseDto getTution(@PathVariable Long tutionId);
	
	

}
