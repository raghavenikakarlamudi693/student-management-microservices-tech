package com.org.tution.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Tution")
public class Tution {
	
	@Id
	@Column(name=" tution_id")
	
	private Long tutionId;
	
	@Column(name=" tution_name")
	private String tutionName;
	
	@Column(name=" tution_address")
	private String tutionAddress;

	public Long getTutionId() {
		return tutionId;
	}

	public void setTutionId(Long tutionId) {
		this.tutionId = tutionId;
	}

	public String getTutionName() {
		return tutionName;
	}

	public void setTutionName(String tutionName) {
		this.tutionName = tutionName;
	}

	public String getTutionAddress() {
		return tutionAddress;
	}

	public void setTutionAddress(String tutionAddress) {
		this.tutionAddress = tutionAddress;
	}

}
