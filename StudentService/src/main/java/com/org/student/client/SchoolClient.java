package com.org.student.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.org.student.dto.SchoolRequestDto;
import com.org.student.dto.SchoolResponseDto;

@FeignClient(name="school-service")

public interface SchoolClient {
	
	@GetMapping("/school/api/{schoolId}")
	SchoolResponseDto getSchool(@PathVariable Long schoolId);
	
	@PutMapping("/school/api/{schoolId}")
	SchoolResponseDto updateSchool(@PathVariable Long schoolId,@RequestBody SchoolRequestDto schoolRequestDto);

}
