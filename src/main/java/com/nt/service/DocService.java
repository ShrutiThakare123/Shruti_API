package com.nt.service;

import java.util.List;

import com.nt.dto.DoctorRequestDto;
import com.nt.dto.DoctorResponseDto;
import com.nt.entity.Doctor;

public interface DocService {
	public List<DoctorResponseDto> getAllRecords();

	public DoctorResponseDto getById(int id);

	public void add(DoctorRequestDto e);

	public void deleteRecordById(int id);

	public void deleteAllRecords();

	public void update(DoctorRequestDto dto);

	public List<DoctorResponseDto> recordBySalary(int sal);
}
