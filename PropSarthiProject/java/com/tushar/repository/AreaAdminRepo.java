package com.tushar.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tushar.Model.AreaAdmin;
import com.tushar.enumClasses.IsActive;

public interface AreaAdminRepo extends JpaRepository<AreaAdmin, Long>{

	AreaAdmin  findByMobile(String mobile);
	
	AreaAdmin findByEmail(String email);
	
	AreaAdmin findByMobileAndLetestOtp(String mobile,String letestOtp);
	
	List<AreaAdmin> findAllByOrderByIdDesc();

	Optional<AreaAdmin> findByAmId(String amId);

	boolean existsByMobile(String mobile);

	List<AreaAdmin> findByIsActiveOrderByCreateAtDesc(IsActive n);

	AreaAdmin getByAmId(String agentId);

	@Query("SELECT DISTINCT a.stateName FROM AreaAdmin a WHERE a.stateName IS NOT NULL ORDER BY a.stateName")
	List<String> findDistinctStateNames();

	@Query("SELECT DISTINCT a.districtName FROM AreaAdmin a WHERE a.stateName = :stateName AND a.districtName IS NOT NULL")
	List<String> findDistrictsByStateName(@Param("stateName") String stateName);


}
