package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.Admin;

public interface AdminRepo extends JpaRepository<Admin, Long>{

	
	Admin  findByMobile(String mobile);
	
	Admin findByEmail(String email);
	
	Admin findByMobileAndLetestOtp(String mobile,String letestOtp);
	
	List<Admin> findAllByOrderByIdDesc();
}
