package com.tushar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tushar.Model.AddOwnLead;

public interface AddOwnLeadRepository extends JpaRepository<AddOwnLead, Long> {
    List<AddOwnLead> findByAddedByCpId(String cpId);
    List<AddOwnLead> findByAddedByAmId(String amId);
}

