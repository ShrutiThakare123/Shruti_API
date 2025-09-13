package com.nt.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.nt.dto.DoctorRequestDto;
import com.nt.dto.DoctorResponseDto;
import com.nt.entity. Doctor;

@Component
public class DoctorMapper {
	
	public  Doctor toEntity( DoctorRequestDto dto) {
		return new  Doctor(dto.getId(), dto.getName(), dto.getDegree(),dto.getExperience(),dto.getSpeciality(),dto.getAge(),dto.getAvailabletime(),dto.getFee());
	}
	
	public  DoctorResponseDto toDto( Doctor d) {
		 DoctorResponseDto dto = new  DoctorResponseDto();
		dto.setdId(d.getId());
		dto.setdName(d.getName());
		dto.setdDegree(d.getDegree());
		dto.setdExperience(d.getExperience());
		dto.setdSpeciality(d.getSpeciality());
		dto.setdAge(d.getAge());
		dto.setdAvailabletime(d.getAvailabletime());
		dto.setdFee(d.getFee());
		return dto;
	}
	
	public List< DoctorResponseDto> toDtoList(List< Doctor> list){
		List< DoctorResponseDto> dtos = new ArrayList<>();
		for( Doctor d : list) {
			DoctorResponseDto dto =toDto(d);
			dtos.add(dto);
		}
		return dtos;
	}
}
