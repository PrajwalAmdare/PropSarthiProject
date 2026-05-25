package com.tushar.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.State;
@Repository
public interface StateRepository extends JpaRepository<State, Long> {
    Optional<State> findByStateId(int stateId);
    
    List<State> findByStateNameIn(List<String> stateNames);
    
    Optional<State> findByStateNameIgnoreCase(String stateName);
}

