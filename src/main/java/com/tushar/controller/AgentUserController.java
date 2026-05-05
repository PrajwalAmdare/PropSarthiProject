package com.tushar.controller;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tushar.DTOs.AgentUserDTO;
import com.tushar.DTOs.ApiResponse;
import com.tushar.Model.agentUser;
import com.tushar.enumClasses.IsActive;
import com.tushar.repository.AgentUserRepo;
import com.tushar.util.UrlUtils;

@RestController
@RequestMapping("/api/AgentUser")
public class AgentUserController extends BaseControler {

    private final AgentUserRepo agentUserRepo;

    AgentUserController(AgentUserRepo agentUserRepo) {
        this.agentUserRepo = agentUserRepo;
    }

	@PostMapping("/sendOtpForRegistration")
	public ResponseEntity<ApiResponse<String>> sendOtp(@RequestParam String MobileNo) {
		try {
			if (agentUserRepo.existsByMobile(MobileNo)) {
				return ResponseEntity.ok(new ApiResponse<>(false, "Mobile number already registered", null));
			}
			String otp = otpService.generateAndSendOtp(MobileNo);

			if (otp != null) {
				return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", null));
			} else {
				return ResponseEntity.ok(new ApiResponse<>(false, "Error Sending OTP", null));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Failed to send OTP: " + e.getMessage(), null));
		}
	}

	@PostMapping("/verifyOtpForRegistration")
	public ResponseEntity<ApiResponse<String>> verifyOtp(@RequestParam String MobileNo,
	                                                     @RequestParam String otp) {
	    try {
	        boolean isVerified = otpService.verifyOtp(MobileNo, otp);

	        if (isVerified) {
	            return ResponseEntity.ok(new ApiResponse<>(true, "OTP Verify Success", null));
	        } else {
	            return ResponseEntity
	                    .status(HttpStatus.BAD_REQUEST)
	                    .body(new ApiResponse<>(false, "Invalid or Expired OTP", null));
	        }

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error verifying OTP: " + e.getMessage(), null));
	    }
	}


	@PostMapping("/SendOTP")
	public ResponseEntity<ApiResponse<String>> sendOTPAPI(@RequestParam String MobileNo) {
		agentUser user = agentUserRepo.findByMobile(MobileNo);
		if (user == null) {
			return ResponseEntity.ok(new ApiResponse<>(false, "User not Found.", null));
		}

		String otp = otpService.generateAndSendOtp(MobileNo);
		if (otp != null) {
			user.setLetestOtp(otp);
			agentUserRepo.save(user);
			return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", MobileNo));
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "OTP sending failed", MobileNo));
		}
	}

	@PostMapping("/VerifyOTPandLogin")
	public ResponseEntity<ApiResponse<AgentUserDTO>> verifyAgentOTP(
	        @RequestParam String MobileNo,
	        @RequestParam String otp,
	        HttpServletRequest request) {

	    try {

	        agentUser a;

	        // PlayStore test OTP
	        if ("1234567890".equals(MobileNo) && "1234".equals(otp)) {
	            a = agentUserRepo.findByMobile(MobileNo);
	        } else {
	            a = agentUserRepo.findByMobileAndLetestOtp(MobileNo, otp);
	        }

	        if (a == null) {
	            return ResponseEntity.ok(new ApiResponse<>(false, "OTP Verify Failed", null));
	        }

	        String basePath = UrlUtils.getBaseImagePath(request);

	        AgentUserDTO dto = AgentUserDTO.fromEntity(a);

	        a.setLetestOtp(null);
	        agentUserRepo.save(a);

	        return ResponseEntity.ok(new ApiResponse<>(true, "OTP Verify Success", dto));

	    } catch (Exception e) {
	        return ResponseEntity.ok(new ApiResponse<>(false, "Error verifying OTP", null));
	    }
	}


	@PostMapping("/Login/Email")
	public ResponseEntity<ApiResponse<agentUser>> loginByEmail(@RequestParam String email,
			@RequestParam String password) {
		try {
			agentUser a = agentUserRepo.findByEmail(email);
			if (a != null && a.getPassword().equals(password)) {
				return ResponseEntity.ok(new ApiResponse<>(true, "Login Success", a));
			}
		} catch (Exception e) {
			// fall through to failure
		}
		return ResponseEntity.ok(new ApiResponse<>(false, "Invalid Username or Password", null));
	}

	@PostMapping("/SignUp")
	public ResponseEntity<ApiResponse<Map<String, Object>>> create(
			@RequestParam MultipartFile aadharCardPhoto,
			@RequestParam(required = false) MultipartFile reraCertificationPhoto,
			@RequestParam(required = false) MultipartFile panCardPhoto,
			@RequestParam(required = false) MultipartFile photo, @RequestParam String name,
			@RequestParam String email, @RequestParam String mobile,
			@RequestParam String mobileAlt, @RequestParam String password,
			@RequestParam String area, @RequestParam String subArea,
			@RequestParam String stateName, @RequestParam String districtName,
			@RequestParam String industryFocus, @RequestParam String propertyFocus) {

		try {
			// Check if mobile already exists
			if (agentUserRepo.existsByMobile(mobile)) {
				return ResponseEntity.ok(new ApiResponse<>(false, "Mobile number already registered", null));
			}

			agentUser user = new agentUser();
			user.setCreateAt(new Date());
			user.setName(name);
			user.setEmail(email);
			user.setMobile(mobile);
			user.setMobileAlt(mobileAlt);
			user.setPassword(password);
			user.setArea(area);
			user.setSubArea(subArea);
			user.setIndustryFocus(industryFocus);
			user.setPropertyFocus(propertyFocus);
			user.setIsActive(IsActive.N);
			user.setStateName(stateName);
			user.setDistrictName(districtName);

			agentUserRepo.save(user);

			long id = user.getId();
			user.setCpId("PCP" + id);

			if (aadharCardPhoto != null)
			user.setAadharCardPhoto(fileStorageService.storeFile(aadharCardPhoto, "agentUser_aadharCardPhoto_" + id));
			if (panCardPhoto != null)
				user.setPanCardPhoto(fileStorageService.storeFile(panCardPhoto, "agentUser_panCardPhoto_" + id));
			if (reraCertificationPhoto != null)
				user.setReraCertificationPhoto(
						fileStorageService.storeFile(reraCertificationPhoto, "agentUser_reraCertificationPhoto_" + id));
			if (photo != null)
				user.setPhoto(fileStorageService.storeFile(photo, "agentUser_Photo_" + id));

			agentUserRepo.save(user);

			Map<String, Object> data = new HashMap<>();
			data.put("id", id);

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", data));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Signup failed: " + e.getMessage(), null));
		}
	}

	@GetMapping("/GetBycpId/{cpId}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getBycpId(
	        @PathVariable String cpId, HttpServletRequest req) {

	    try {
	        String basePath = UrlUtils.getBaseImagePath(req);

	        Optional<agentUser> userOpt = agentUserRepo.getByCpId(cpId);
	        if (!userOpt.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse<>(false, "User not found", null));
	        }
	        AgentUserDTO dto = AgentUserDTO.fromEntity(userOpt.get());

	        Map<String, Object> data = new HashMap<>();
	        data.put("data", dto);
	        data.put("image path", basePath);

	        return ResponseEntity.ok(new ApiResponse<>(true, "Success", data));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}

	@PutMapping("updateDetails/{id}")
	public ResponseEntity<ApiResponse<Void>> updateDetails(@PathVariable String id, @RequestParam String name,
			@RequestParam String mobileAlt, @RequestParam String area,
			@RequestParam String industryFocus, @RequestParam String propertyFocus) {

		agentUser user = agentUserRepo.findById(Long.parseLong(id))
				.orElseThrow(() -> new IllegalArgumentException("Agent not found with id: " + id));
		user.setName(name);
		user.setMobileAlt(mobileAlt);
		user.setArea(area);
		user.setIndustryFocus(industryFocus);
		user.setPropertyFocus(propertyFocus);
		agentUserRepo.save(user);

		return ResponseEntity.ok(new ApiResponse<>(true, "Update Success", null));
	}

	@PutMapping("updatePassword/{id}")
	public ResponseEntity<ApiResponse<Void>> updatePassword(@PathVariable String id,
			@RequestParam String password) {
		agentUser user = agentUserRepo.findById(Long.parseLong(id))
				.orElseThrow(() -> new IllegalArgumentException("Agent not found with id: " + id));
		user.setPassword(password);
		agentUserRepo.save(user);
		return ResponseEntity.ok(new ApiResponse<>(true, "Password updated", null));
	}

	@GetMapping("/AllUser")
	public ResponseEntity<ApiResponse<List<AgentUserDTO>>> allUser(HttpServletRequest req) {
	    try {
	    	String basePath = UrlUtils.getBaseImagePath(req);
	        List<agentUser> all = agentUserRepo.findAllByOrderByIdDesc();

	        List<AgentUserDTO> dtoList = all.stream()
	                                        .map(entity -> {
	                                            AgentUserDTO dto = AgentUserDTO.fromEntity(entity);
	                                            dto.setBasePath(basePath);
	                                            return dto;
	                                        })
	                                        .collect(Collectors.toList());

	        return ResponseEntity.ok(new ApiResponse<>(true, "Success", dtoList));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}

	@GetMapping("/getAgentsByStatusAndLocation/{status}/{stateName}/{districtName}")
	public ResponseEntity<ApiResponse<List<AgentUserDTO>>> getAgentsByStatusAndLocation(
	        @PathVariable IsActive status,
	        @PathVariable String stateName,
	        @PathVariable String districtName,
	        HttpServletRequest req) {
	    try {
	        String basePath = UrlUtils.getBaseImagePath(req);

	        List<agentUser> agents = agentUserRepo
	            .findByIsActiveAndStateNameAndDistrictNameOrderByCreateAtDesc(status, stateName, districtName);

	        List<AgentUserDTO> dtoList = agents.stream()
	                .map(entity -> {
	                    AgentUserDTO dto = AgentUserDTO.fromEntity(entity);
	                    dto.setBasePath(basePath);
	                    return dto;
	                })
	                .collect(Collectors.toList());

	        String message = String.format("%s agents from %s, %s fetched",
	                (status == IsActive.Y ? "Active" : "Inactive"), districtName, stateName);

	        return ResponseEntity.ok(new ApiResponse<>(true, message, dtoList));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}
	
	
	@GetMapping("/getAgentsByStatus/{status}")
	public ResponseEntity<ApiResponse<List<AgentUserDTO>>> getAgentsByStatus(
	        @PathVariable IsActive status,
	        HttpServletRequest req) {
	    try {
	        String basePath = UrlUtils.getBaseImagePath(req);

	        List<agentUser> agents = agentUserRepo.findByIsActiveOrderByCreateAtDesc(status);

	        List<AgentUserDTO> dtoList = agents.stream()
	                .map(entity -> {
	                    AgentUserDTO dto = AgentUserDTO.fromEntity(entity);
	                    dto.setBasePath(basePath);
	                    return dto;
	                })
	                .collect(Collectors.toList());

	        String message = (status == IsActive.Y ? "Active" : "Inactive") + " agents fetched";

	        return ResponseEntity.ok(new ApiResponse<>(true, message, dtoList));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}
	
	@GetMapping("/countAgentsByStatus/{status}")
	public ResponseEntity<ApiResponse<Long>> countAgentsByStatus(@PathVariable IsActive status) {
	    try {
	        Long count = agentUserRepo.countByIsActive(status);
	        String message = (status == IsActive.Y ? "Active" : "Inactive") + " agent count fetched";

	        return ResponseEntity.ok(new ApiResponse<>(true, message, count));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}


	@PutMapping("/updateAgentStatus/{cpId}")
	public ResponseEntity<ApiResponse<Void>> updateAgentStatus(
	        @PathVariable String cpId,
	        @RequestParam String areaAdminId,
	        @RequestParam IsActive status) {

	    Optional<agentUser> userOpt = agentUserRepo.getByCpId(cpId);

	    if (!userOpt.isPresent()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new ApiResponse<>(false, "Agent not found with cpId: " + cpId, null));
	    }

	    agentUser user = userOpt.get();
	    user.setIsActive(status);
	    user.setUpdateAt(new Date());
	    user.setUpdatedBy(areaAdminId);
	    agentUserRepo.save(user);

	    String message = (status == IsActive.Y) ? "Agent verified" : "Agent blocked";
	    return ResponseEntity.ok(new ApiResponse<>(true, message, null));
	}

	
	@DeleteMapping("/deleteAgentUser/{id}")
	public ResponseEntity<ApiResponse<String>> deleteAgentUser(@PathVariable Long id) {
	    try {
	        java.util.Optional<agentUser> optional = agentUserRepo.findById(id);
	        if (!optional.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse<>(false, "Agent User not found", null));
	        }
	        
	        agentUser admin = optional.get();

	        // ✅ Unassign leads first to avoid ConstraintViolationException
	        List<com.tushar.Model.Lead> leads = leadsRepo.findByAssignedAgent_CpId(admin.getCpId());
	        for (com.tushar.Model.Lead lead : leads) {
	            lead.setAssignedAgent(null);
	            leadsRepo.save(lead);
	        }

	        if (admin.getAadharCardPhoto() != null) {
	            fileStorageService.deleteFile(admin.getAadharCardPhoto());
	        }
	        if (admin.getReraCertificationPhoto() != null) {
	            fileStorageService.deleteFile(admin.getReraCertificationPhoto());
	        }
	        if (admin.getPhoto() != null) {
	            fileStorageService.deleteFile(admin.getPhoto());
	        }
	        agentUserRepo.deleteById(id);

	        return ResponseEntity.ok(new ApiResponse<>(true, "Agent User deleted successfully", null));
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error deleting Agent User: " + e.getMessage(), null));
	    }
	}

}
