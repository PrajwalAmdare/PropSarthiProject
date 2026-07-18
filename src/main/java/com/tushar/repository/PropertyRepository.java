package com.tushar.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class PropertyRepository {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<Object[]> getAllPropertyType() {
		try {
			return jdbcTemplate.query(
				"SELECT id, type FROM property_type",
				(rs, rowNum) -> new Object[]{rs.getInt("id"), rs.getString("type")}
			);
		} catch (Exception e) {
			List<Object[]> fallback = new ArrayList<>();
			fallback.add(new Object[]{1, "Residential"});
			fallback.add(new Object[]{2, "Commercial"});
			fallback.add(new Object[]{3, "Apartment"});
			fallback.add(new Object[]{4, "Villa"});
			fallback.add(new Object[]{5, "Plot"});
			fallback.add(new Object[]{6, "Home"});
			return fallback;
		}
	}

	public List<Object[]> getAllBHKConfiguration() {
		try {
			return jdbcTemplate.query(
				"SELECT sr, room FROM bhkconfiguration",
				(rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("room")}
			);
		} catch (Exception e) {
			List<Object[]> fallback = new ArrayList<>();
			fallback.add(new Object[]{1, "1 BHK"});
			fallback.add(new Object[]{2, "2 BHK"});
			fallback.add(new Object[]{3, "3 BHK"});
			fallback.add(new Object[]{4, "4 BHK"});
			fallback.add(new Object[]{5, "5+ BHK"});
			return fallback;
		}
	}

	public List<Object[]> getAllFurnishingStatus() {
		try {
			return jdbcTemplate.query(
				"SELECT sr, status FROM furnishing_status",
				(rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("status")}
			);
		} catch (Exception e) {
			List<Object[]> fallback = new ArrayList<>();
			fallback.add(new Object[]{1, "FURNISHED"});
			fallback.add(new Object[]{2, "SEMI_FURNISHED"});
			fallback.add(new Object[]{3, "UNFURNISHED"});
			return fallback;
		}
	}

	public List<Object[]> getAllConstructionStatus() {
		try {
			return jdbcTemplate.query(
				"SELECT sr, status FROM construction_status",
				(rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("status")}
			);
		} catch (Exception e) {
			List<Object[]> fallback = new ArrayList<>();
			fallback.add(new Object[]{1, "READY_TO_MOVE"});
			fallback.add(new Object[]{2, "UNDER_CONSTRUCTION"});
			fallback.add(new Object[]{3, "PRE_LAUNCH"});
			return fallback;
		}
	}

	public List<Object[]> getAllAmenities() {
		try {
			return jdbcTemplate.query(
				"SELECT sr, name FROM amenities",
				(rs, rowNum) -> new Object[]{rs.getInt("sr"), rs.getString("name")}
			);
		} catch (Exception e) {
			List<Object[]> fallback = new ArrayList<>();
			fallback.add(new Object[]{1, "Gym"});
			fallback.add(new Object[]{2, "Pool"});
			fallback.add(new Object[]{3, "Lift"});
			fallback.add(new Object[]{4, "Parking"});
			fallback.add(new Object[]{5, "Power Backup"});
			fallback.add(new Object[]{6, "Security"});
			return fallback;
		}
	}
	
}
