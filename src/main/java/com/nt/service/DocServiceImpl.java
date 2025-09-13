package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.DocDao;
import com.nt.dto.DoctorRequestDto;
import com.nt.dto.DoctorResponseDto;
import com.nt.entity.Doctor;
import com.nt.mapper.DoctorMapper;

@Service
public class DocServiceImpl implements DocService {

	@Autowired
	private DocDao dao;

	@Autowired
	private DoctorMapper mapper;

	public List<DoctorResponseDto> getAllRecords() {
		List<Doctor> list = dao.findAll();
		List<DoctorResponseDto> dtos = mapper.toDtoList(list);
		return dtos;
	}

	public DoctorResponseDto getById(int id) {
		Optional<Doctor> opt = dao.findById(id);
		Doctor d = opt.get();
		DoctorResponseDto dto = mapper.toDto(d);
		return dto;
	}

	public void add(DoctorRequestDto dto) {
		Doctor d = mapper.toEntity(dto);
		dao.save(d);
	}

	public void deleteRecordById(int id) {
		dao.deleteById(id);
	}

	public void deleteAllRecords() {
		dao.deleteAll();
	}

	public void update(DoctorRequestDto dto) {
		Doctor d = mapper.toEntity(dto);
		dao.save(d);

	}

	public List<DoctorResponseDto> recordByFee(int fee) {
		List<Doctor> list = dao.findByFee(fee);
		List<DoctorResponseDto> dtos = mapper.toDtoList(list);
		return dtos;
	}

	@Override
	public List<DoctorResponseDto> recordBySalary(int sal) {
		// TODO Auto-generated method stub
		return null;
	}

	
	

}
