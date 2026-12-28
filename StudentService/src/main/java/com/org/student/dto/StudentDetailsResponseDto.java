package com.org.student.dto;

public class StudentDetailsResponseDto {
	
	private Long id;
	private String sName;
	private Integer sAge;
	private String sGender;
	
	private Long schoolId;
	private SchoolResponseDto school;
	
	private Long tutionId;
	private TutionReponseDto tution;
	

	public Long getTutionId() {
		return tutionId;
	}

	public void setTutionId(Long tutionId) {
		this.tutionId = tutionId;
	}

	public TutionReponseDto getTution() {
		return tution;
	}

	public void setTution(TutionReponseDto tution) {
		this.tution = tution;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getsName() {
		return sName;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}

	public Integer getsAge() {
		return sAge;
	}

	public void setsAge(Integer sAge) {
		this.sAge = sAge;
	}

	public String getsGender() {
		return sGender;
	}

	public void setsGender(String sGender) {
		this.sGender = sGender;
	}

	public Long getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}

	public SchoolResponseDto getSchool() {
		return school;
	}

	public void setSchool(SchoolResponseDto school) {
		this.school = school;
	}
	
	
	
	
	

}
