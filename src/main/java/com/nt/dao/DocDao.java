package com.nt.dao;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nt.entity.Doctor;

@Repository
public interface DocDao extends CrudRepository<Doctor, Integer>{
	
	List<Doctor> findAll();

	//JPQL
	//@Query(value = "select d from Doctor d where d.fee=:f")
	//@Query(value = "select * from emp where sal=?",nativeQuery = true)
	
	
    //✅ Sahi (kyunki entity me "fee" field hai)
   // List<Doctor> findByFeeGreaterThan(int fee);

    // Agar exact match chahiye
    //List<Doctor> findByFee(int fee);
	List<Doctor> findByFee(int fee);
    List<Doctor> findByFeeGreaterThan(int fee);
    List<Doctor> findByNameAndFee(String name, int fee);
   
	List<Doctor> findByDegree(String degree);

	List<Doctor> findByTime(String time);

	List<Doctor> findByExp(int exp);

	List<Doctor> findByFeeOrderByFeeAsc(int fee);

}

