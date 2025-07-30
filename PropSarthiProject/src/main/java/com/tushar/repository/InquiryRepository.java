package com.tushar.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.Inquiry;
import com.tushar.enumClasses.IsActive;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long> {
    List<Inquiry> findByProperty_Id(long propertyId);
    List<Inquiry> findByCustomer_cId(String cId);
    
    Page<Inquiry> findByProperty_AreaAdmin_AmIdAndProperty_IsActive(String areaAdminAmId, IsActive isActive, Pageable pageable);
	List<Inquiry> findByProperty_StateNameIgnoreCaseAndProperty_DistrictNameIgnoreCaseAndLeadFlag(String stateName,
			String districtName, boolean leadFlag);


}

