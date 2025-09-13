package com.nt.dto;

public class DoctorResponseDto {
	//private static final int eSal = 0;
	private int dId;
	private String dName;
	private String dDegree;
	private String dExperience;
	private String dSpeciality;
	private int dAge;
	private String dAvailabletime;
	private int dFee;
	
	public DoctorResponseDto() {
	}

	public DoctorResponseDto(int dId, String dName, String dDegree,String dExperience,String dSpeciality,int dAge,String dAvailabletime,int dFee) {
		super();
		this.dId = dId;
		this.dName = dName;
		this.dDegree = dDegree;
		this.dExperience = dExperience;
		this.dSpeciality = dSpeciality;
		this.dAge = dAge;
		this.dAvailabletime = dAvailabletime;
		this.dFee = dFee;

		

	}

	public int getdId() {
		return dId;
	}

	public void setdId(int dId) {
		this.dId = dId;
	}

	public String getdName() {
		return dName;
	}

	public void setdName( String dName) {
		this.dName = dName;
	}

	public String getdDegree() {
		return dDegree;
	}

	public void setdDegree(String dDegree) {
		this.dDegree = dDegree;
	}
	public String getdExperience() {
		return dExperience ;
	}

	public void setdExperience (String dExperience ) {
		this.dExperience  = dExperience ;
	}
	
	public String getdSpeciality() {
		return dSpeciality ;
	}

	public void setdSpeciality (String dSpeciality ) {
		this.dSpeciality  = dSpeciality ;
	}
	public int getdAge() {
		return dAge;
	}

	public void setdAge(int dAge) {
		this.dAge = dAge;
	}
	public String getdAvailabletime() {
		return dAvailabletime;
	}

	public void setdAvailabletime(String dAvailabletime) {
		this.dAvailabletime = dAvailabletime;
	}
	public int getdFee() {
		return dFee;
	}

	public void setdFee(int dFee) {
		this.dFee = dFee;
	}
	


	
}



