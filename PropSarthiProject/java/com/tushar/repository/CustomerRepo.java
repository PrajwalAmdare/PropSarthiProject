package com.tushar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.Customers;

public interface CustomerRepo extends JpaRepository<Customers, Long>{

	Customers findByMobile(String mob);
	
	Customers findByEmail(String email);
	
	Customers findByMobileAndLetestOtp(String mobile,String letestOtp);
	
	List<Customers> findAllByOrderByIdDesc();
	
	Optional<Customers> findBycId(String cId);

	boolean existsByMobile(String mobile);

	boolean existsByEmail(String email);


}
