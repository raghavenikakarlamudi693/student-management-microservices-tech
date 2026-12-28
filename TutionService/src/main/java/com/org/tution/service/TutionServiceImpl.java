package com.org.tution.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.org.tution.model.Tution;
import com.org.tution.repository.TutionRepository;

@Service
public class TutionServiceImpl implements TutionService {
	
	private final TutionRepository tutionRepository;
	
	TutionServiceImpl(TutionRepository tutionRepository)
	{
		this.tutionRepository=tutionRepository;
	}
	
	
	public Tution createTution(Tution tution)
	{
		Tution t = new Tution();
		
		t.setTutionId(tution.getTutionId());
		t.setTutionName(tution.getTutionName());
		t.setTutionAddress(tution.getTutionAddress());
		
		tutionRepository.save(t);
		return t;
		
		
	}
	
	public List<Tution> getAllTution()
	{
		return tutionRepository.findAll();
	}
	
	public Tution getTutionById(Long tutionId)
	{
		return tutionRepository.findById(tutionId).orElseThrow();
	}

}
