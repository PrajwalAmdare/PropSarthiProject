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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tushar.DTOs.AddNotesDTO;
import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.LeadDTO;
import com.tushar.Model.AddNotes;
import com.tushar.Model.AddOwnLead;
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
		
		// ✅ Check if inquiry is already a lead to prevent duplicates
		if (inquiry.isLeadFlag()) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(new ApiResponse<>(false, "Inquiry with ID " + inquiryId + " has already been converted to a Lead.", null));
		}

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

		// ✅ Notify Admin and Agent about the status change
		try {
			String agentToken = (updatedLead.getAssignedAgent() != null) ? updatedLead.getAssignedAgent().getFcmToken() : null;
			String adminToken = null;
			if (updatedLead.getAssingBy() != null) {
				adminToken = areaAdminRepo.findByAmId(updatedLead.getAssingBy())
						.map(com.tushar.Model.AreaAdmin::getFcmToken).orElse(null);
			}
			notificationService.notifyLeadStatusChanged(adminToken, agentToken, leadId, status.name());
		} catch (Exception e) {
			e.printStackTrace();
		}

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
	
	@GetMapping("/getLeadsByAreaAdmin")
	public ResponseEntity<ApiResponse<List<LeadDTO>>> getLeadsByAreaAdmin(@RequestParam String areaAdminId) {

	    List<Lead> leads = leadsRepo.findByAssingBy(areaAdminId);

	    if (leads.isEmpty()) {
	        return ResponseEntity.ok(new ApiResponse<>(true, "No leads found", Collections.emptyList()));
	    }

	    List<LeadDTO> leadDTOs = leads.stream()
	            .map(LeadDTO::fromEntity)
	            .collect(Collectors.toList());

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
	
	@PostMapping("/saveOwnLead")
    public ResponseEntity<?> saveOwnLead(@RequestBody AddOwnLead lead) {
        lead.setCreateAt(LocalDateTime.now());
        lead.setLeadFlag(true);
        AddOwnLead saved = addOwnLeadRepository.save(lead);
        return ResponseEntity.ok(new ApiResponse<>(true, "Lead saved", saved));
    }

    @GetMapping("/getOwnLeadByAgent")
    public ResponseEntity<List<AddOwnLead>> getByCpId(@RequestParam String cpId) {
        return ResponseEntity.ok(addOwnLeadRepository.findByAddedByCpId(cpId));
    }

    @GetMapping("/getOwnLeadByAreaAdmin")
    public ResponseEntity<List<AddOwnLead>> getByAmId(@RequestParam String amId) {
        return ResponseEntity.ok(addOwnLeadRepository.findByAddedByAmId(amId));
    }

    @GetMapping("/getAllOwnLeads")
    public ResponseEntity<List<AddOwnLead>> getAllOwnLeads() {
        return ResponseEntity.ok(addOwnLeadRepository.findAll());
    }

    
	// ✅ 1. Save note by agent for a lead
	@PostMapping("/{leadId}/saveNotes")
	public ResponseEntity<ApiResponse<AddNotesDTO>> addNote(@RequestParam(required = false) String visitType,
			@RequestParam(required = false) String title, @RequestParam(required = false) String remark,
			@RequestParam(required = false) String date, // Accept yyyy-MM-dd
			@RequestParam(required = false) String time, // Accept HH:mm or HH:mm:ss
			@PathVariable Long leadId, @RequestParam(required = false) String agentUserId,
			@RequestParam(required = false) String areaAdminAMid,
			 @RequestParam(required = false) MultipartFile image ) {
		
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

		 AddNotes note = new AddNotes();
		    note.setVisitType(visitType);
		    note.setTitle(title);
		    note.setRemark(remark);
		    note.setStatus(IsActive.Y);
		    note.setDate(date != null && !date.isEmpty() ? java.sql.Date.valueOf(date) : null);
		    note.setTime(time != null && !time.isEmpty() ?
		            java.sql.Time.valueOf(time.matches("^\\d{2}:\\d{2}$") ? time + ":00" : time) : null);
		    note.setLead(leadOpt.get());

		    // Save image file if present
		    if (image != null && !image.isEmpty()) {
		        String imagePath = fileStorageService.storeFile(image, "note_" + leadId);
		        note.setImagePath(imagePath);
		    }

		    AddNotes saved = addNotesRepo.save(note);

		    AddNotesDTO dto = new AddNotesDTO();
		    dto.setLeadId(saved.getLead().getId());
		    dto.setVisitType(saved.getVisitType());
		    dto.setTitle(saved.getTitle());
		    dto.setRemark(saved.getRemark());
		    dto.setDate(saved.getDate());
		    dto.setTime(saved.getTime());
		    dto.setImagePath(saved.getImagePath());

		    return ResponseEntity.ok(new ApiResponse<>(true, "Note saved with image", dto));
		}
	
	@GetMapping("/notesByLead/{leadId}")
	public ResponseEntity<ApiResponse<List<AddNotesDTO>>> getNotesByLeadId(@PathVariable Long leadId) {
	    List<AddNotes> notes = addNotesRepo.findByLead_IdAndStatus(leadId, IsActive.Y); // optional: filter active

	    if (notes.isEmpty()) {
	        return ResponseEntity.ok(new ApiResponse<>(true, "No notes found for leadId: " + leadId, Collections.emptyList()));
	    }

	    List<AddNotesDTO> noteDTOs = notes.stream()
	            .map(note -> {
	                AddNotesDTO dto = new AddNotesDTO();
	                dto.setLeadId(note.getLead().getId());
	                dto.setVisitType(note.getVisitType());
	                dto.setTitle(note.getTitle());
	                dto.setImagePath(note.getImagePath());
	                dto.setRemark(note.getRemark());
	                dto.setDate(note.getDate());
	                dto.setTime(note.getTime());
	                return dto;
	            })
	            .collect(Collectors.toList());

	    return ResponseEntity.ok(new ApiResponse<>(true, "Notes fetched successfully", noteDTOs));
	}


	@GetMapping("/notesByLeadAndVisitType")
	public ResponseEntity<ApiResponse<List<AddNotesDTO>>> getNotesByLeadIdAndVisitType(
	        @RequestParam Long leadId,
	        @RequestParam(required = false) String visitType) {

	    List<AddNotes> notes;

	    if (visitType != null && !visitType.trim().isEmpty()) {
	        notes = addNotesRepo.findByLead_IdAndVisitTypeIgnoreCaseAndStatus(leadId, visitType.trim(), IsActive.Y);
	    } else {
	        notes = addNotesRepo.findByLead_IdAndStatus(leadId, IsActive.Y);
	    }

	    if (notes.isEmpty()) {
	        return ResponseEntity.ok(new ApiResponse<>(true, "No notes found", Collections.emptyList()));
	    }

	    List<AddNotesDTO> dtoList = notes.stream()
	            .map(note -> {
	                AddNotesDTO dto = new AddNotesDTO();
	                dto.setLeadId(note.getLead().getId());
	                dto.setVisitType(note.getVisitType());
	                dto.setTitle(note.getTitle());
	                dto.setImagePath(note.getImagePath());
	                dto.setRemark(note.getRemark());
	                dto.setDate(note.getDate());
	                dto.setTime(note.getTime());
	                return dto;
	            })
	            .collect(Collectors.toList());

	    return ResponseEntity.ok(new ApiResponse<>(true, "Notes fetched successfully", dtoList));
	}
	
	
	@GetMapping("/countAllLeads")
	public ResponseEntity<ApiResponse<Long>> countAllLeads() {
	    try {
	        Long count = leadsRepo.count();
	        return ResponseEntity.ok(new ApiResponse<>(true, "Total properties in system", count));
	    } catch (Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(new ApiResponse<>(false, "Error occurred: " + ex.getMessage(), null));
	    }
	}

}
