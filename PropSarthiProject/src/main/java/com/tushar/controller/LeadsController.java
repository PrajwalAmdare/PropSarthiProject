package com.tushar.controller;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
					.body(new ApiResponse<>(false, "Inquiry not found", null));
		}

		Inquiry inquiry = inquiryOpt.get();
		inquiry.setLeadFlag(true);
		inquiryRepository.save(inquiry);

		Optional<agentUser> agentOpt = agentUserRepo.getByCpId(assignedAgentId);
		if (!agentOpt.isPresent()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiResponse<>(false, "Agent not found", null));
		}

		Lead lead = new Lead();
		lead.setInquiry(inquiry);
		lead.setAssignedAgent(agentOpt.get());
		lead.setStatus(LeadStatus.Proccessing);
		lead.setCreatedAt(LocalDateTime.now());
		lead.setAssingBy(areaAdminId);
		lead.setIsActive(IsActive.Y);

		leadsRepo.save(lead);

		LeadDTO leadDTO = LeadDTO.fromEntity(lead);

		return ResponseEntity.ok(new ApiResponse<>(true, "Lead created successfully", leadDTO));
	}

	@GetMapping("/countByAgent/{cpId}")
	public ResponseEntity<ApiResponse<Long>> getTotalLeadsByAgentCpId(@PathVariable String cpId) {
		Long count = leadsRepo.countByAssignedAgent_CpId(cpId);
		return ResponseEntity.ok(new ApiResponse<>(true, "Total leads count fetched", count));
	}

	
	
	@GetMapping("/countByAgentAndStatus")
	public ResponseEntity<ApiResponse<Long>> getLeadsCountByAgentCpIdAndStatus(@RequestParam String cpId,
			@RequestParam LeadStatus status) {

		Long count = leadsRepo.countByAssignedAgent_CpIdAndStatus(cpId, status);
		return ResponseEntity.ok(new ApiResponse<>(true, "Leads count fetched by status", count));
	}
	
	 // ✅ 1. Save note by agent for a lead
	@PostMapping("/saveNotes")
	public ResponseEntity<ApiResponse<AddNotesDTO>> addNote(
			@RequestParam(required = false) String visitType,
	        @RequestParam(required = false) String title,
	        @RequestParam(required = false) String remark,
	        @RequestParam(required = false) Date date,
	        @RequestParam(required = false) Time time,
	        @RequestParam(required = false) Long leadId,
	        @RequestParam(required = false) Long agentUserId,
	        @RequestParam(required = false) String areaAdminAMid
	        
	) {
	    Optional<Lead> leadOpt = leadsRepo.findById(leadId);
	    if (!leadOpt.isPresent()) {
	        return ResponseEntity.badRequest()
	                .body(new ApiResponse<>(false, "Lead not found", null));
	    }

	    // Save the note
	    AddNotes note = new AddNotes();
	    note.setVisitType(visitType);
	    note.setTitle(title);
	    note.setRemark(remark);
	    note.setStatus(IsActive.Y);  
	    note.setDate(date);
	    note.setTime(time);
	    note.setLead(leadOpt.get());

	    AddNotes saved = addNotesRepo.save(note);

	    // Prepare response DTO
	    AddNotesDTO responseDTO = new AddNotesDTO();
	    responseDTO.setVisitType(saved.getVisitType());
	    responseDTO.setTitle(saved.getTitle());
	    responseDTO.setRemark(saved.getRemark());
	    responseDTO.setDate(saved.getDate());
	    responseDTO.setTime(saved.getTime());
	    responseDTO.setLeadId(saved.getLead().getId());

	    ApiResponse<AddNotesDTO> response = new ApiResponse<>(true, "Note saved successfully", responseDTO);
	    return ResponseEntity.ok(response);
	}



	/*
	 * @GetMapping("/GetById/{id}") public ResponseEntity<ApiResponse<Lead>>
	 * getById(@PathVariable String id, HttpServletRequest req) { try { String
	 * basePath = req.getRequestURL().toString().split("/api/Leads/GetById")[0] +
	 * "/images";
	 * 
	 * Lead Lead = leadsRepo.getById(Long.parseLong(id));
	 * Lead.setCustomers(customerRepo.getById(Long.parseLong(leads.getCustomerId()))
	 * ); leads.setPropertySite(propertySiteRepository.getById(Long.parseLong(leads.
	 * getPropertyId()))); leads.setLeadHistory(leadHistoryRepo.findByLeadId(id));
	 * 
	 * // Optionally add basePath in a wrapper class or as part of data if needed
	 * 
	 * ApiResponse<Leads> response = new ApiResponse<>(true, "Success", leads);
	 * return new ResponseEntity<>(response, HttpStatus.OK); } catch (Exception e) {
	 * ApiResponse<Leads> response = new ApiResponse<>(false, e.getMessage(), null);
	 * return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR); } }
	 * 
	 * 
	 * @GetMapping("/AllLead") public ResponseEntity<ApiResponse<List<Leads>>>
	 * allLead() { List<Leads> leadsList = leadsRepo.findAllByOrderByIdDesc();
	 * ApiResponse<List<Leads>> response = new ApiResponse<>(true, "Success",
	 * leadsList); return new ResponseEntity<>(response, HttpStatus.OK); }
	 * 
	 * @GetMapping("/LeadsByCustomer") public ResponseEntity<ApiResponse<Object>>
	 * leadsByCustomer(@RequestParam("CustomerId") String customerId) { return
	 * ResponseEntity.ok(new ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByCustomerId(customerId))); }
	 * 
	 * @GetMapping("/LeadsByProperty") public ResponseEntity<ApiResponse<Object>>
	 * leadsByProperty(@RequestParam("PropertyId") String propertyId) { return
	 * ResponseEntity.ok(new ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByPropertyId(propertyId))); }
	 * 
	 * @GetMapping("/LeadsByAgent") public ResponseEntity<ApiResponse<Object>>
	 * leadsByAgent(@RequestParam("AgentId") String agentId) { return
	 * ResponseEntity.ok(new ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByAgentId(agentId))); }
	 * 
	 * @GetMapping("/LeadsByCustomer/Status") public
	 * ResponseEntity<ApiResponse<Object>> leadsByCustomerAndStatus(
	 * 
	 * @RequestParam("CustomerId") String customerId,
	 * 
	 * @RequestParam String status) { return ResponseEntity.ok(new
	 * ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByCustomerIdAndStatus(customerId,
	 * LeadStatus.valueOf(status)))); }
	 * 
	 * @GetMapping("/LeadsByProperty/Status") public
	 * ResponseEntity<ApiResponse<Object>> leadsByPropertyAndStatus(
	 * 
	 * @RequestParam("PropertyId") String propertyId,
	 * 
	 * @RequestParam String status) { return ResponseEntity.ok(new
	 * ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByPropertyIdAndStatus(propertyId,
	 * LeadStatus.valueOf(status)))); }
	 * 
	 * @GetMapping("/LeadsByAgent/Status") public
	 * ResponseEntity<ApiResponse<Object>> leadsByAgentAndStatus(
	 * 
	 * @RequestParam("AgentId") String agentId,
	 * 
	 * @RequestParam String status) { return ResponseEntity.ok(new
	 * ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByAgentIdAndStatus(agentId, LeadStatus.valueOf(status)))); }
	 * 
	 * @GetMapping("/Leads/Status") public ResponseEntity<ApiResponse<Object>>
	 * leadsByStatus(@RequestParam String status) { return ResponseEntity.ok(new
	 * ApiResponse<>(true, "Fetched Successfully",
	 * leadsRepo.findByStatus(LeadStatus.valueOf(status)))); }
	 * 
	 * @PutMapping("assignAgent/{Lid}") public
	 * ResponseEntity<ApiResponse<LeadHistory>> assignAgent(
	 * 
	 * @PathVariable String Lid,
	 * 
	 * @RequestParam String agentId,
	 * 
	 * @RequestParam("AreaAdminId") String areaAdminId,
	 * 
	 * @RequestParam String discription) { Leads lead =
	 * leadsRepo.getById(Long.parseLong(Lid));
	 * 
	 * lead.setAgentId(agentId); lead.setAgentAssignDate(new Date());
	 * lead.setStatus(LeadStatus.Processing); lead.setCreateAt(new Date());
	 * lead.setCreatedBy("SaId_" + areaAdminId); leadsRepo.save(lead);
	 * 
	 * LeadHistory history = new LeadHistory();
	 * history.setLeadId(Integer.parseInt(Lid));
	 * history.setAgentId(Integer.parseInt(agentId));
	 * history.setAgentAssignDate(lead.getAgentAssignDate());
	 * history.setCreateAt(new Date()); history.setCreatedBy("SaId_" + agentId);
	 * history.setIsActive(IsActive.Y); history.setStatus(LeadStatus.Processing);
	 * leadHistoryRepo.save(history);
	 * 
	 * return ResponseEntity.ok(new ApiResponse<>(true, "Update Success",history));
	 * }
	 * 
	 * @PutMapping("Addfeedback/{Lid}") public
	 * ResponseEntity<ApiResponse<LeadHistory>> feedback(
	 * 
	 * @PathVariable String Lid,
	 * 
	 * @RequestParam String agentId,
	 * 
	 * @RequestParam String leadStatus,
	 * 
	 * @RequestParam String feedback) {
	 * 
	 * Leads lead = leadsRepo.getById(Long.parseLong(Lid)); lead.setUpdateAt(new
	 * Date()); lead.setStatus(LeadStatus.valueOf(leadStatus));
	 * leadsRepo.save(lead);
	 * 
	 * LeadHistory history = new LeadHistory();
	 * history.setLeadId(Integer.parseInt(Lid));
	 * history.setAgentId(Integer.parseInt(agentId));
	 * history.setAgentAssignDate(lead.getAgentAssignDate());
	 * history.setFeedback(feedback); history.setCreateAt(new Date());
	 * history.setCreatedBy("Aid" + agentId); history.setIsActive(IsActive.Y);
	 * history.setStatus(LeadStatus.valueOf(leadStatus));
	 * leadHistoryRepo.save(history);
	 * 
	 * return ResponseEntity.ok(new ApiResponse<>(true, "Update Success",history));
	 * }
	 */

}
