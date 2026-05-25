package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.StateDistrict;

@Repository
public interface StateDistrictRepository extends JpaRepository<StateDistrict, Long> {
    List<StateDistrict> findByStateId(int stateId);
    
    List<StateDistrict> findByStateIdAndDistrictNameIn(int stateId, List<String> districtNames);
}

