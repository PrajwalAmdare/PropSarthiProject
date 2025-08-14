package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tushar.Model.AddOwnLead;

@Repository
public interface AddOwnLeadRepository extends JpaRepository<AddOwnLead, Long> {
    List<AddOwnLead> findByAddedByCpId(String cpId);
    List<AddOwnLead> findByAddedByAmId(String amId);
}

