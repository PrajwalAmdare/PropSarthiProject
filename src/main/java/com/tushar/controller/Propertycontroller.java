package com.tushar.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tushar.repository.PropertyRepository;

@RestController
@CrossOrigin(origins = "*",allowedHeaders = "*")
@RequestMapping("/api/master")
public class Propertycontroller extends BaseControler{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@GetMapping("/health")
	public ResponseEntity<String> healthCheck() {
		return ResponseEntity.ok("API is UP - Version 1.2");
	}

	@GetMapping("/listAllInfo")
	public ResponseEntity<Map<String, Object>> listAllInfo() {
		Map<String, Object> info = new HashMap<>();
		info.put("current_db", jdbcTemplate.queryForObject("SELECT DATABASE()", String.class));
		info.put("all_databases", jdbcTemplate.queryForList("SHOW DATABASES", String.class));
		info.put("tables_in_current_db", jdbcTemplate.queryForList("SHOW TABLES", String.class));
		return ResponseEntity.ok(info);
	}
	
	@GetMapping("/PropertyTypeList")
	public ResponseEntity<Map> getPropertyType(){
		
		Map m=new HashMap();
		m.put("data", propertyRepository.getAllPropertyType());
		m.put("status", true);
		return new ResponseEntity<Map>(m,HttpStatus.OK);
		
	}
	
	@GetMapping("/AmenitiesList")
	public ResponseEntity<Map> getAllAmenities(){
		
		Map m=new HashMap();
		m.put("data", propertyRepository.getAllAmenities());
		m.put("status", true);
		return new ResponseEntity<Map>(m,HttpStatus.OK);
		
	}
	
	@GetMapping("/AllConstructionStatusList")
	public ResponseEntity<Map> getAllConstructionStatus(){
		
		Map m=new HashMap();
		m.put("data", propertyRepository.getAllConstructionStatus());
		m.put("status", true);
		return new ResponseEntity<Map>(m,HttpStatus.OK);
		
	}
	
	@GetMapping("/FurnishingStatusList")
	public ResponseEntity<Map> getAllFurnishingStatus(){
		
		Map m=new HashMap();
		m.put("data", propertyRepository.getAllFurnishingStatus());
		m.put("status", true);
		return new ResponseEntity<Map>(m,HttpStatus.OK);
		
	}
	
	@GetMapping("/BHKConfiguration")
	public ResponseEntity<Map> getbhkConfiguration(){
		
		Map m=new HashMap();
		m.put("data", propertyRepository.getAllBHKConfiguration());
		m.put("status", true);
		return new ResponseEntity<Map>(m,HttpStatus.OK);
		
	}

}
