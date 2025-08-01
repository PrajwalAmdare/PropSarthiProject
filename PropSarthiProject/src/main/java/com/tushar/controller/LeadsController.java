package com.tushar.controller;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tushar.DTOs.AddNotesDTO;
import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.LeadDTO;
import com.tushar.Model.AddNotes;
import com.tushar.Model.Inquiry;
import com.tushar.Model.Lead;
import com.tushar.Model.agentUser;
import com.tushar.enumClasses.IsActive;
import com.tushar.enumClasses.LeadStatus;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/api/Leads")
public class LeadsController extends BaseControler {

	@PostMapping("/saveLead")
	public ResponseEntity<ApiResponse<LeadDTO>> convertInquiryToLead(@RequestParam Long inquiryId,
			@RequestParam String assignedAgentId, @RequestParam String areaAdminId) {
		Optional<Inquiry> inquiryOpt = inquiryRepository.findById(inquiryId);
		if (!inquiryOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Inquiry not found with id: " + inquiryId, null));
		}

		Optional<agentUser> agentOpt = agentUserRepo.getByCpId(assignedAgentId);
		if (!agentOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Agent not found with cpId: " + assignedAgentId, null));
		}

		Inquiry inquiry = inquiryOpt.get();
		inquiry.setLeadFlag(true);
		inquiryRepository.save(inquiry);

		Lead lead = new Lead();
		lead.setInquiry(inquiry);
		lead.setAssignedAgent(agentOpt.get());
		lead.setStatus(LeadStatus.Proccessing);
		lead.setCreatedAt(LocalDateTime.now());
		lead.setAssingBy(areaAdminId);
		lead.setIsActive(IsActive.Y);
		leadsRepo.save(lead);

		return ResponseEntity.ok(new ApiResponse<>(true, "Lead created successfully", LeadDTO.fromEntity(lead)));
	}

	@PutMapping("/updateLeadStatus/{leadId}")
	public ResponseEntity<ApiResponse<LeadDTO>> updateLeadStatus(@PathVariable Long leadId,
			@RequestParam LeadStatus status) {

		Optional<Lead> leadOpt = leadsRepo.findById(leadId);
		if (!leadOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Lead not found with id: " + leadId, null));
		}

		Lead lead = leadOpt.get();
		lead.setStatus(status);
		lead.setUpdatedAt(LocalDateTime.now());
		Lead updatedLead = leadsRepo.save(lead);

		return ResponseEntity
				.ok(new ApiResponse<>(true, "Lead status updated successfully", LeadDTO.fromEntity(updatedLead)));
	}

	@GetMapping("/getLeadsByAssingByAndStatus/{assingBy}/{status}")
	public ResponseEntity<ApiResponse<List<LeadDTO>>> getLeadsByAssingByAndStatus(@PathVariable String assingBy,
			@PathVariable LeadStatus status) {

		List<Lead> leads = leadsRepo.findByAssingByAndStatus(assingBy, status);

		if (leads.isEmpty()) {
			return ResponseEntity
					.ok(new ApiResponse<>(true, "No leads found for assingBy: " + assingBy, Collections.emptyList()));
		}

		List<LeadDTO> leadDTOs = leads.stream().map(LeadDTO::fromEntity).collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponse<>(true, "Leads fetched successfully", leadDTOs));
	}

	@GetMapping("/getLeadsByAgentCpIdAndStatus")
	public ResponseEntity<ApiResponse<List<LeadDTO>>> getLeadsByAgentCpIdAndStatus(@RequestParam String cpId,
			@RequestParam LeadStatus status) {

		List<Lead> leads = leadsRepo.findByAssignedAgent_CpIdAndStatus(cpId, status);

		if (leads.isEmpty()) {
			return ResponseEntity.ok(new ApiResponse<>(true, "No leads found", Collections.emptyList()));
		}

		List<LeadDTO> leadDTOs = leads.stream().map(LeadDTO::fromEntity).collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponse<>(true, "Leads fetched successfully", leadDTOs));
	}

	@GetMapping("/countByAgent/{cpId}")
	public ResponseEntity<ApiResponse<Long>> getTotalLeadsByAgentCpId(@PathVariable String cpId) {
		Long count = leadsRepo.countByAssignedAgent_CpId(cpId);
		return ResponseEntity.ok(new ApiResponse<>(true, "Total leads count fetched", count));
	}

	@GetMapping("/countByAgentAndStatus")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getLeadsCountByAgentCpIdAndStatus(@RequestParam String cpId,
			@RequestParam LeadStatus status) {

		Long count = leadsRepo.countByAssignedAgent_CpIdAndStatus(cpId, status);

		Map<String, Object> responseMap = new HashMap<>();
		responseMap.put("count", count);
		responseMap.put("status", status.name());

		return ResponseEntity.ok(new ApiResponse<>(true, "Leads count fetched by status", responseMap));
	}

	// ✅ 1. Save note by agent for a lead
	@PostMapping("/{leadId}/saveNotes")
	public ResponseEntity<ApiResponse<AddNotesDTO>> addNote(@RequestParam(required = false) String visitType,
			@RequestParam(required = false) String title, @RequestParam(required = false) String remark,
			@RequestParam(required = false) String date, // Accept yyyy-MM-dd
			@RequestParam(required = false) String time, // Accept HH:mm or HH:mm:ss
			@PathVariable Long leadId, @RequestParam(required = false) String agentUserId,
			@RequestParam(required = false) String areaAdminAMid) {
		Optional<Lead> leadOpt = leadsRepo.findById(leadId);
		if (!leadOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Lead not found with id: " + leadId, null));
		}

		// Convert date and time manually
		java.sql.Date sqlDate = null;
		java.sql.Time sqlTime = null;
		try {
			if (date != null && !date.isEmpty()) {
				sqlDate = java.sql.Date.valueOf(date); // Must be yyyy-MM-dd
			}
			if (time != null && !time.isEmpty()) {
				if (time.matches("^\\d{2}:\\d{2}$")) {
					time += ":00"; // Convert to HH:mm:ss
				}
				sqlTime = java.sql.Time.valueOf(time);
			}
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new ApiResponse<>(false,
					"Invalid date or time format. Expected date: yyyy-MM-dd, time: HH:mm or HH:mm:ss", null));
		}

		// Save the note
		AddNotes note = new AddNotes();
		note.setVisitType(visitType);
		note.setTitle(title);
		note.setRemark(remark);
		note.setStatus(IsActive.Y);
		note.setDate(sqlDate);
		note.setTime(sqlTime);
		note.setLead(leadOpt.get());

		AddNotes saved = addNotesRepo.save(note);

		AddNotesDTO responseDTO = new AddNotesDTO();
		responseDTO.setVisitType(saved.getVisitType());
		responseDTO.setTitle(saved.getTitle());
		responseDTO.setRemark(saved.getRemark());
		responseDTO.setDate(saved.getDate());
		responseDTO.setTime(saved.getTime());
		responseDTO.setLeadId(saved.getLead().getId());

		return ResponseEntity.ok(new ApiResponse<>(true, "Note saved successfully", responseDTO));
	}

}
