package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.AddNotes;
import com.tushar.enumClasses.IsActive;


public interface AddNotesRepo extends JpaRepository<AddNotes, Long>{

	List<AddNotes> findByLead_IdAndStatus(Long leadId, IsActive status);

	List<AddNotes> findByLead_Id(Long leadId);

	List<AddNotes> findByLead_IdAndVisitTypeIgnoreCaseAndStatus(Long leadId, String visitType, IsActive status);
	
	List<AddNotes> findByLead_IdAndVisitType(Long leadId,String visitType);
}
