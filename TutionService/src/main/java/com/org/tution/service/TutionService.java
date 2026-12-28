package com.org.tution.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.org.tution.model.Tution;

@Service
public interface TutionService {
	
	 Tution createTution(Tution tution);
	 
	 List<Tution> getAllTution();
	 
	 Tution getTutionById(Long tutionId);

}
