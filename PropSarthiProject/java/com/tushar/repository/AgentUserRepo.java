package com.tushar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.agentUser;
import com.tushar.enumClasses.IsActive;

public interface AgentUserRepo extends JpaRepository<agentUser, Long>{

	agentUser  findByMobile(String mobile);
	
	agentUser findByEmail(String email);
	
	agentUser findByMobileAndLetestOtp(String mobile,String letestOtp);
	
	List<agentUser> findAllByOrderByIdDesc();

	boolean existsByMobile(String mobile);

	List<agentUser> findByIsActiveAndStateNameAndDistrictNameOrderByCreateAtDesc(IsActive isActive, String stateName, String districtName);


	Optional<agentUser> getByCpId(String agentId);

	List<agentUser> findByIsActiveOrderByCreateAtDesc(IsActive status);

	Long countByIsActive(IsActive status);

}
