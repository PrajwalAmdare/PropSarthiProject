package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tushar.Model.Lead;
import com.tushar.Model.agentUser;
import com.tushar.enumClasses.LeadStatus;

public interface LeadsRepo extends JpaRepository<Lead, Long>{

	
	 
	  
	 
	  
	  List<Lead> findAllByOrderByIdDesc();
	 
	
	Long countByAssignedAgent_CpId(String cpId);
	Long countByAssignedAgent_CpIdAndStatus(String cpId, LeadStatus status);
	List<Lead> findByAssignedAgent_CpIdAndStatus(String cpId, LeadStatus status);

}
