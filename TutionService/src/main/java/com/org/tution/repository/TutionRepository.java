package com.org.tution.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.org.tution.model.Tution;

@Repository
public interface TutionRepository extends JpaRepository<Tution,Long>{

}
