package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.Lead;
import com.tushar.enumClasses.LeadStatus;

public interface LeadsRepo extends JpaRepository<Lead, Long>{
	  
	List<Lead> findAllByOrderByIdDesc();
	Long countByAssignedAgent_CpId(String cpId);
	Long countByAssignedAgent_CpIdAndStatus(String cpId, LeadStatus status);
	List<Lead> findByAssignedAgent_CpIdAndStatus(String cpId, LeadStatus status);

	List<Lead> findByAssignedAgent_CpId(String cpId);
	List<Lead> findByAssingByAndStatus(String assingBy, LeadStatus status);
	List<Lead> findByAssingBy(String assingBy);
	List<Lead> findByInquiry_Id(long inquiryId);
}
