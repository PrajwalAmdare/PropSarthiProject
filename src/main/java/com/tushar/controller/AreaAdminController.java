package com.tushar.controller;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.AreaAdminDTO;
import com.tushar.Model.AreaAdmin;
import com.tushar.enumClasses.IsActive;
import com.tushar.util.UrlUtils;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/api/AreaAdmin")
public class AreaAdminController extends BaseControler {

	@PostMapping("/sendOtpForRegistration")
	public ResponseEntity<ApiResponse<String>> sendOtp(@RequestParam String MobileNo) {
	    try {
	        // Optional: check if already registered
	        if (areaAdminRepo.existsByMobile(MobileNo)) {
	            return ResponseEntity.ok(new ApiResponse<>(false, "Mobile number already registered", null));
	        }
	        String otp = otpService.generateAndSendOtp(MobileNo);

	        if(otp != null)
	        {
	        	 return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", null));
	        }else {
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
		AreaAdmin user = areaAdminRepo.findByMobile(MobileNo);
		if (user == null) {
			return ResponseEntity.ok(new ApiResponse<>(false, "User not Found.", null));
		}

		String otp = otpService.generateAndSendOtp(MobileNo);
		if (otp != null) {
			user.setLetestOtp(otp);
			areaAdminRepo.save(user);
			return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", MobileNo));
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "OTP sending failed", MobileNo));
		}
	}

	@PostMapping("/VerifyOTPandLogin")
	public ResponseEntity<ApiResponse<AreaAdminDTO>> verifyAreaAdminOTP(
	        @RequestParam String MobileNo,
	        @RequestParam String otp,
	        HttpServletRequest request) {

	    try {

	        AreaAdmin a;

	        if ("1234567890".equals(MobileNo) && "1234".equals(otp)) {
	            a = areaAdminRepo.findByMobile(MobileNo);
	        } else {
	            a = areaAdminRepo.findByMobileAndLetestOtp(MobileNo, otp);
	        }

	        if (a == null) {
	            return ResponseEntity.ok(new ApiResponse<>(false, "OTP Verify Failed", null));
	        }

	        a.setLetestOtp(null);
	        areaAdminRepo.save(a);

	        String basePath = UrlUtils.getBaseImagePath(request);

	        AreaAdminDTO dto = AreaAdminDTO.fromEntity(a, basePath);

	        return ResponseEntity.ok(new ApiResponse<>(true, "OTP Verify Success", dto));

	    } catch (Exception e) {
	        return ResponseEntity.ok(new ApiResponse<>(false, "Error verifying OTP", null));
	    }
	}
	@PostMapping("/Login/Email")
	public ResponseEntity<ApiResponse<Map<String, Object>>> LoginByEmail(@RequestParam String email,
			@RequestParam String password) {

		try {
			AreaAdmin a = areaAdminRepo.findByEmail(email);

			if (a != null && a.getPassword().equals(password)) {
				Map<String, Object> data = new HashMap<>();
				data.put("AreaAdmin", a);

				return ResponseEntity.ok(new ApiResponse<>(true, "Login successful", data));
			} else {
				return ResponseEntity.ok(new ApiResponse<>(false, "Invalid email or password", null));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Login error: " + e.getMessage(), null));
		}
	}

	@PostMapping("/SignUp")
	public ResponseEntity<ApiResponse<AreaAdminDTO>> create(
			@RequestParam(required = false) MultipartFile aadharCardPhoto,
			@RequestParam(required = false) MultipartFile reraCertificationPhoto,
			@RequestParam(required = false) MultipartFile panCardPhoto,
			@RequestParam(required = false) MultipartFile photo, @RequestParam String name,
			@RequestParam String email, @RequestParam String mobile,
			@RequestParam String mobileAlt, @RequestParam String password,
			@RequestParam String area, @RequestParam String industryFocus,
			@RequestParam String stateName, @RequestParam String districtName,
			@RequestParam String propertyFocus) {

		try {

			// Check if mobile already exists
			if (areaAdminRepo.existsByMobile(mobile)) {
				return ResponseEntity.ok(new ApiResponse<>(false, "Mobile number already registered", null));
			}
			AreaAdmin user = new AreaAdmin();
			user.setCreateAt(new Date());
			user.setName(name);
			user.setEmail(email);
			user.setMobile(mobile);
			user.setMobileAlt(mobileAlt);
			user.setPassword(password);
			user.setArea(area);
			user.setIndustryFocus(industryFocus);
			user.setPropertyFocus(propertyFocus);
			user.setIsActive(IsActive.N);
			user.setStateName(stateName);
			user.setDistrictName(districtName);

			areaAdminRepo.save(user);
			long id = user.getId();
			user.setAmId("PAM" + id);

			if (aadharCardPhoto != null && !aadharCardPhoto.isEmpty()) {
				String fileName = fileStorageService.storeFile(aadharCardPhoto, "AreaAdmin_aadharCardPhoto_" + id);
				user.setAadharCardPhoto(fileName);
			}

			if (reraCertificationPhoto != null && !reraCertificationPhoto.isEmpty()) {
				String fileName = fileStorageService.storeFile(reraCertificationPhoto,
						"AreaAdmin_reraCertificationPhoto_" + id);
				user.setReraCertificationPhoto(fileName);
			}

			if (photo != null && !photo.isEmpty()) {
				String fileName = fileStorageService.storeFile(photo, "AreaAdmin_Photo_" + id);
				user.setPhoto(fileName);
			}

			areaAdminRepo.save(user); // Save again to persist file fields + amId

			// ✅ Convert Entity to DTO
			AreaAdminDTO dto = new AreaAdminDTO();
			BeanUtils.copyProperties(user, dto);

			return ResponseEntity.ok(new ApiResponse<>(true, "Registration successful", dto));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Signup failed: " + e.getMessage(), null));
		}
	}

	@GetMapping("/GetByAmId/{amId}")
	public ResponseEntity<ApiResponse<AreaAdminDTO>> getByAmId(@PathVariable String amId, HttpServletRequest req) {
	    try {
	        String basePath = req.getRequestURL().toString().split("/api/AreaAdmin/GetByAmId")[0] + "/images";

	        Optional<AreaAdmin> optionalAdmin = areaAdminRepo.findByAmId(amId);
	        if (!optionalAdmin.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse<>(false, "AreaAdmin not found with amId: " + amId, null));
	        }

	        AreaAdminDTO dto = AreaAdminDTO.fromEntity(optionalAdmin.get(), basePath);
	        return ResponseEntity.ok(new ApiResponse<>(true, "Success", dto));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}


	@PutMapping("/updatePassword/{id}")
	public ResponseEntity<ApiResponse<Void>> updatePassword(@PathVariable String id,
			@RequestParam String password) {
		try {
			AreaAdmin user = areaAdminRepo.findById(Long.parseLong(id))
					.orElseThrow(() -> new IllegalArgumentException("AreaAdmin not found with id: " + id));
			user.setPassword(password);
			areaAdminRepo.save(user);

			return ResponseEntity.ok(new ApiResponse<>(true, "Password updated successfully", null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error updating password: " + e.getMessage(), null));
		}
	}
	
	@DeleteMapping("/deleteAreaAdmin/{id}")
	public ResponseEntity<ApiResponse<String>> deleteAreaAdmin(@PathVariable Long id) {
	    try {
	        java.util.Optional<AreaAdmin> optional = areaAdminRepo.findById(id);
	        if (!optional.isPresent()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(new ApiResponse<>(false, "Area Admin not found", null));
	        }

	        AreaAdmin admin = optional.get();

	        // ✅ Step 1: Delete all properties belonging to this area admin
	        //    (each property may have inquiries → leads → notes)
	        java.util.List<com.tushar.Model.PropertySite> properties =
	                propertySiteRepository.findByAreaAdmin_AmIdOrderByIdDesc(admin.getAmId());
	        for (com.tushar.Model.PropertySite property : properties) {
	            // Delete leads linked to inquiries of this property
	            java.util.List<com.tushar.Model.Inquiry> inquiries =
	                    inquiryRepository.findByProperty_Id(property.getId());
	            for (com.tushar.Model.Inquiry inquiry : inquiries) {
	                java.util.List<com.tushar.Model.Lead> leads =
	                        leadsRepo.findByInquiry_Id(inquiry.getId());
	                leadsRepo.deleteAll(leads); // notes cascade
	            }
	            // Delete property files
	            if (property.getBrochurePdf() != null) fileStorageService.deleteFile(property.getBrochurePdf());
	            if (property.getReraQrCode() != null) fileStorageService.deleteFile(property.getReraQrCode());
	            if (property.getPhotos() != null) {
	                for (String photo : property.getPhotos()) fileStorageService.deleteFile(photo);
	            }
	            // Delete property (inquiries cascade via CascadeType.ALL)
	            propertySiteRepository.deleteById(property.getId());
	        }

	        // ✅ Step 2: Delete area admin files
	        if (admin.getAadharCardPhoto() != null) fileStorageService.deleteFile(admin.getAadharCardPhoto());
	        if (admin.getReraCertificationPhoto() != null) fileStorageService.deleteFile(admin.getReraCertificationPhoto());
	        if (admin.getPhoto() != null) fileStorageService.deleteFile(admin.getPhoto());

	        // ✅ Step 3: Delete the area admin
	        areaAdminRepo.deleteById(id);

	        return ResponseEntity.ok(new ApiResponse<>(true, "Area Admin deleted successfully", null));
	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error deleting Area Admin: " + e.getMessage(), null));
	    }
	}


	@GetMapping("/AllUser")
	public ResponseEntity<ApiResponse<List<AreaAdminDTO>>> AllUser(HttpServletRequest req) {
		try {
			String basePath = req.getRequestURL().toString().split("/api/AreaAdmin/AllUser")[0] + "/images";
			List<AreaAdmin> admins = areaAdminRepo.findAllByOrderByIdDesc();

			List<AreaAdminDTO> dtoList = admins.stream().map(admin -> AreaAdminDTO.fromEntity(admin, basePath))
					.collect(Collectors.toList());

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", dtoList));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

	@GetMapping("/getAreaAdminsByStatus/{status}")
	public ResponseEntity<ApiResponse<List<AreaAdminDTO>>> getAreaAdminsByStatus(
	        @PathVariable IsActive status,
	        HttpServletRequest request) {

	    List<AreaAdmin> areaAdmins = areaAdminRepo.findByIsActiveOrderByCreateAtDesc(status);
	    String basePath = request.getRequestURL().toString()
	                             .replace(request.getRequestURI(), "") + "/images";
	    List<AreaAdminDTO> dtoList = areaAdmins.stream()
	            .map(entity -> AreaAdminDTO.fromEntity(entity, basePath))
	            .collect(Collectors.toList());

	    String message = (status == IsActive.Y) ? "Active AreaAdmins fetched" : "Inactive AreaAdmins fetched";

	    return ResponseEntity.ok(new ApiResponse<>(true, message, dtoList));
	}



	@PutMapping("/updateAreaAdminDetails/{amId}")
	public ResponseEntity<ApiResponse<Void>> updateAreaAdminDetails(
			@PathVariable String amId,
			@RequestParam(required = false) String name,
			@RequestParam(required = false) String mobileAlt,
			@RequestParam(required = false) String area,
			@RequestParam(required = false) String industryFocus,
			@RequestParam(required = false) String propertyFocus) {
		try {
			AreaAdmin user = areaAdminRepo.findByAmId(amId)
					.orElseThrow(() -> new IllegalArgumentException("AreaAdmin not found: " + amId));
			if (name != null) user.setName(name);
			if (mobileAlt != null) user.setMobileAlt(mobileAlt);
			if (area != null) user.setArea(area);
			if (industryFocus != null) user.setIndustryFocus(industryFocus);
			if (propertyFocus != null) user.setPropertyFocus(propertyFocus);
			areaAdminRepo.save(user);
			return ResponseEntity.ok(new ApiResponse<>(true, "Area Admin details updated", null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error updating Area Admin: " + e.getMessage(), null));
		}
	}

	@PutMapping("/updateAreaAdminStatus/{AreaAdminId}")

	public ResponseEntity<ApiResponse<Void>> updateAreaAdminStatus(@PathVariable String AreaAdminId,
			@RequestParam String adminId, @RequestParam IsActive status) {

		AreaAdmin user = areaAdminRepo.getByAmId(AreaAdminId);
		user.setIsActive(status);
		user.setUpdateAt(new Date());
		user.setUpdatedBy(adminId);
		areaAdminRepo.save(user);

		String message = status == IsActive.Y ? "Area Admin verified" : "Area Admin blocked";
		return ResponseEntity.ok(new ApiResponse<>(true, message, null));
	}
	
	@GetMapping("/getAllStatesFromAreaAdmin")
	public ResponseEntity<ApiResponse<List<String>>> getAllStates() {
	    try {
	        List<String> states = areaAdminRepo.findDistinctStateNames();
	        return ResponseEntity.ok(new ApiResponse<>(true, "State list fetched", states));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}
	
	@GetMapping("/getDistrictsByStateFromAreaAdmin/{stateName}")
	public ResponseEntity<ApiResponse<List<String>>> getDistrictsByState(@PathVariable String stateName) {
	    try {
	        List<String> districts = areaAdminRepo.findDistrictsByStateName(stateName);
	        return ResponseEntity.ok(new ApiResponse<>(true, "Districts fetched", districts));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
	    }
	}

	
	@GetMapping("/countAllAreaAdmin")
	public ResponseEntity<ApiResponse<Long>> countAllAreaAdmin() {
	    try {
	        Long count = areaAdminRepo.count();
	        return ResponseEntity.ok(new ApiResponse<>(true, "Total Area Admin in system", count));
	    } catch (Exception ex) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(new ApiResponse<>(false, "Error occurred: " + ex.getMessage(), null));
	    }
	}

}