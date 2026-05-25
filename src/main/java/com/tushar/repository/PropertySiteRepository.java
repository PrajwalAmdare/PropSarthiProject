package com.tushar.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;

public interface PropertySiteRepository extends JpaRepository<PropertySite, Long> {

	@Modifying
	@Transactional
	@Query(value = "UPDATE property_site SET create_at=now() WHERE id=:id", nativeQuery = true)
	void updateCreateDate(@Param(value = "id") Long id);

	@Modifying
	@Transactional
	@Query(value = "UPDATE property_site SET update_at=now() WHERE id=:id", nativeQuery = true)
	void updateUpdatedDate(@Param(value = "id") Long id);

	PropertySite getById(long parseInt);

	List<PropertySite> findByAreaAdmin_Id(String areaAdminId);

	List<PropertySite> findAllByOrderByIdDesc();

	List<PropertySite> findAllByIsActiveOrderByIdDesc(IsActive flag);

	List<PropertySite> findByAreaAdmin_AmIdOrderByIdDesc(String areaAdminId);

	@Query("SELECT DISTINCT p.stateName FROM PropertySite p WHERE p.stateName IS NOT NULL AND p.isActive = com.tushar.enumClasses.IsActive.Y")
	List<String> findDistinctActiveStateNames();

	@Query("SELECT DISTINCT p.districtName FROM PropertySite p WHERE p.stateName = :stateName AND p.districtName IS NOT NULL AND p.isActive = com.tushar.enumClasses.IsActive.Y")
	List<String> findDistinctActiveDistrictNames(@Param("stateName") String stateName);

	@Query("SELECT DISTINCT p.stateName FROM PropertySite p WHERE p.stateName IS NOT NULL")
	List<String> findDistinctStates();

	@Query("SELECT DISTINCT p.districtName FROM PropertySite p WHERE p.stateName = :stateName AND p.districtName IS NOT NULL")
	List<String> findDistrictsByState(@Param("stateName") String stateName);

	List<PropertySite> findByIsActiveAndStateNameIgnoreCaseAndDistrictNameIgnoreCaseOrderByIdDesc(
			IsActive isActive, String stateName, String districtName);

	Long countByAreaAdmin_AmId(String amId);

	Long countByIsActive(IsActive status);

	List<PropertySite> findByIsActiveOrderByCreateAtDesc(IsActive status);

	PropertySite findAllById(String id);

}
