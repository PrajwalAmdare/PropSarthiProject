package com.tushar.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class  PropertyRepository {

	@Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Object[]> getAllPropertyType() {
        return jdbcTemplate.query(
            "SELECT id, type FROM property_type",
            (rs, rowNum) -> new Object[]{rs.getInt("id"), rs.getString("type")}
        );
    }

    public List<Object[]> getAllBHKConfiguration() {
        return jdbcTemplate.query(
            "SELECT sr, room FROM bhkconfiguration",
            (rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("room")}
        );
    }

    public List<Object[]> getAllFurnishingStatus() {
        return jdbcTemplate.query(
            "SELECT sr, status FROM furnishing_status",
            (rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("status")}
        );
    }

    public List<Object[]> getAllConstructionStatus() {
        return jdbcTemplate.query(
            "SELECT sr, status FROM construction_status",
            (rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("status")}
        );
    }

    public List<Object[]> getAllAmenities() {
        return jdbcTemplate.query(
            "SELECT sr, name FROM amenities",
            (rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("name")}
        );
    }
    
}
