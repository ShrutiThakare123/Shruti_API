package com.nt.cntrl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.dto.DoctorRequestDto;
import com.nt.dto.DoctorResponseDto;
import com.nt.service.DocService;

@CrossOrigin("*")
@RestController
@RequestMapping("/doctors")
public class DoctorController {
	
	@Autowired
	private DocService service;
	
	@GetMapping("/fee/{fee}")
	public List<DoctorResponseDto> recordByFee(@PathVariable int fee){
		List<DoctorResponseDto> list = service.recordBySalary(fee);
		return list;
	}
	
	@DeleteMapping
	public String deleteAllRecords() {
		service.deleteAllRecords();
		return "deleted";
	}
	
	@DeleteMapping("/id/{id}")
	public String deleteRecordById(@PathVariable int id) {
		service.deleteRecordById(id);
		return "deleted";
	}
	//employees/add
	@PostMapping
	public ResponseEntity<String> add(@RequestBody DoctorRequestDto dto) {
		service.add(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("added");
	}
	
	@PutMapping
	public String update(@RequestBody DoctorRequestDto dto) {
		service.update(dto);
		return "added";
	}
	
	//doctors
	@GetMapping
	public ResponseEntity<List<DoctorResponseDto>> getAllRecords(){
		List<DoctorResponseDto> list = service.getAllRecords();
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(list);
	}

	@GetMapping("/id/{i}")
	public ResponseEntity<DoctorResponseDto> getById(@PathVariable("i") int id) {
		DoctorResponseDto e =  service.getById(id);
		return ResponseEntity.status(HttpStatus.OK).body(e);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}