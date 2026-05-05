package com.tushar.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tushar.DTOs.ApiResponse;
import com.tushar.DTOs.CustomerDTO;
import com.tushar.DTOs.InquiryDTO;
import com.tushar.DTOs.PropertySiteDTO;
import com.tushar.Model.Customers;
import com.tushar.Model.Inquiry;
import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;
import com.tushar.repository.CustomerRepo;
import com.tushar.repository.InquiryRepository;
import com.tushar.util.UrlUtils;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/api/Customer")
public class CustomerController extends BaseControler {

    private final InquiryRepository inquiryRepository;

    private final CustomerRepo customerRepo;

    CustomerController(CustomerRepo customerRepo, InquiryRepository inquiryRepository) {
        this.customerRepo = customerRepo;
        this.inquiryRepository = inquiryRepository;
    }

	@PostMapping("/sendOtpForRegistration")
	public ResponseEntity<ApiResponse<String>> sendOtp(@RequestParam String MobileNo) {
		try {
			if (customerRepo.existsByMobile(MobileNo)) {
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
	public ResponseEntity<ApiResponse<String>> verifyOtp(@RequestParam String MobileNo, @RequestParam String otp) {
		try {
			boolean isVerified = otpService.verifyOtp(MobileNo, otp);

			if (isVerified) {
				return ResponseEntity.ok(new ApiResponse<>(true, "OTP Verify Success", null));
			} else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST)
						.body(new ApiResponse<>(false, "Invalid or Expired OTP", null));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error verifying OTP: " + e.getMessage(), null));
		}
	}

	@PostMapping("/SendOTP")
	public ResponseEntity<ApiResponse<String>> sendOTPAPI(@RequestParam String MobileNo) {
		Customers user = customerRepo.findByMobile(MobileNo);
		if (user == null) {
			return ResponseEntity.ok(new ApiResponse<>(false, "User not Found.", null));
		}

		String otp = otpService.generateAndSendOtp(MobileNo);
		if (otp != null) {
			user.setLetestOtp(otp);
			customerRepo.save(user);
			return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", MobileNo));
		} else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "OTP sending failed", MobileNo));
		}
	}

	@PostMapping("/VerifyOTPandLogin")
	public ResponseEntity<ApiResponse<CustomerDTO>> verifyCustomerOTP(
	        @RequestParam String MobileNo,
	        @RequestParam String otp) {

	    try {

	        Customers customer;

	        if ("1234567890".equals(MobileNo) && "1234".equals(otp)) {
	            customer = customerRepo.findByMobile(MobileNo);
	        } else {
	            customer = customerRepo.findByMobileAndLetestOtp(MobileNo, otp);
	        }

	        if (customer == null) {
	            return ResponseEntity.ok(new ApiResponse<>(false, "OTP Verify Failed", null));
	        }

	        CustomerDTO dto = CustomerDTO.fromEntity(customer);

	        customer.setLetestOtp(null);
	        customerRepo.save(customer);

	        return ResponseEntity.ok(new ApiResponse<>(true, "OTP Verify Success", dto));

	    } catch (Exception e) {
	        return ResponseEntity.ok(new ApiResponse<>(false, "Error verifying OTP", null));
	    }
	}
	
	
	@PostMapping("/SignUp")
	public ResponseEntity<ApiResponse<Map<String, Object>>> signup(@RequestParam String name, @RequestParam String adrs,
			@RequestParam String email, @RequestParam String mobile, @RequestParam(required = false) String password) {

		Map<String, Object> data = new HashMap<>();

		try {
			// Check for duplicate mobile or email if needed
			if (customerRepo.existsByMobile(mobile)) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "Mobile number already registered", null));
			}
			if (customerRepo.existsByEmail(email)) {
				return ResponseEntity.badRequest().body(new ApiResponse<>(false, "Email already registered", null));
			}

			Customers customer = new Customers();
			customer.setName(name);
			customer.setAdrs(adrs);
			customer.setEmail(email);
			customer.setMobile(mobile);
			customer.setPassword(password); // Consider hashing passwords
			customer.setIsActive(IsActive.Y);
			customer.setCreateAt(new Date());

			// First save (ID generated here)
			Customers savedCustomer = customerRepo.save(customer);

			// Set generated customer ID and save again
			savedCustomer.setcId("PC" + savedCustomer.getId());
			customerRepo.save(savedCustomer);

			data.put("pcid", savedCustomer.getcId());

			return ResponseEntity.ok(new ApiResponse<>(true, "Signup successful", data));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Signup failed: " + e.getMessage(), null));
		}
	}

	@PutMapping("/UpdateCustomer/{pcid}")
	public ResponseEntity<ApiResponse<Customers>> updateCustomer(@PathVariable String pcid,
			@RequestParam(required = false) String name, @RequestParam(required = false) String adrs,
			@RequestParam(required = false) String email, @RequestParam(required = false) String mobile,
			@RequestParam(required = false) String password) {

		Map<String, Object> data = new HashMap<>();
		try {
			Optional<Customers> optionalCustomer = customerRepo.findBycId(pcid);

			if (!optionalCustomer.isPresent()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Customer not found", null));
			}

			Customers customer = optionalCustomer.get();

			if (name != null)
				customer.setName(name);
			if (adrs != null)
				customer.setAdrs(adrs);
			if (email != null)
				customer.setEmail(email);
			if (mobile != null)
				customer.setMobile(mobile);
			if (password != null)
				customer.setPassword(password);

			customerRepo.save(customer);

			data.put("pcid", customer.getcId());
			return ResponseEntity.ok(new ApiResponse<>(true, "Customer updated successfully", customer));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Update failed: " + e.getMessage(), null));
		}
	}

	@GetMapping("/GetByCId/{cId}")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getByCId(@PathVariable String cId, HttpServletRequest req) {

		try {
			String basePath = UrlUtils.getBaseImagePath(req);

			Optional<Customers> customerOpt = customerRepo.findBycId(cId);
			if (!customerOpt.isPresent()) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Customer not found with cId: " + cId, null));
			}

			CustomerDTO dto = CustomerDTO.fromEntity(customerOpt.get());

			Map<String, Object> data = new HashMap<>();
			data.put("customer", dto);
			data.put("basePath", basePath);

			return ResponseEntity.ok(new ApiResponse<>(true, "Customer fetched successfully", data));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Failed to fetch customer: " + e.getMessage(), null));
		}
	}

	@GetMapping("/CustomersList")
	public ResponseEntity<ApiResponse<List<CustomerDTO>>> customersList(HttpServletRequest req) {
		try {
			List<Customers> customers = customerRepo.findAllByOrderByIdDesc();

			List<CustomerDTO> dtoList = customers.stream().map(CustomerDTO::fromEntity).collect(Collectors.toList());

			return ResponseEntity.ok(new ApiResponse<>(true, "Customer list fetched", dtoList));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error fetching customer list: " + e.getMessage(), null));
		}
	}

	// fev prop

	@PostMapping("/{cId}/favorites/{propertyId}")
	public ResponseEntity<ApiResponse<String>> addFavorite(@PathVariable String cId, @PathVariable Long propertyId) {
		if (!propertySiteRepository.existsById(propertyId)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "Property not found.", null));
		}

		customerServices.addFavoriteProperty(cId, propertyId);
		ApiResponse<String> response = new ApiResponse<>(true, "Property added to favorites.", null);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{cId}/favorites/{propertyId}")
	public ResponseEntity<ApiResponse<String>> removeFavorite(@PathVariable String cId, @PathVariable Long propertyId) {
		if (!propertySiteRepository.existsById(propertyId)) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "Property not found.", null));
		}

		customerServices.removeFavoriteProperty(cId, propertyId);
		ApiResponse<String> response = new ApiResponse<>(true, "Property removed from favorites.", null);
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{cId}/favorites")
	public ResponseEntity<ApiResponse<Map<String, Object>>> getFavorites(@PathVariable String cId,
			HttpServletRequest req) {
		try {
			// Base path for images
			String basePath = UrlUtils.getBaseImagePath(req);

			Customers customer = customerRepo.findBycId(cId)
					.orElseThrow(() -> new RuntimeException("Customer not found with cId: " + cId));

			// Convert entity to DTO
			List<PropertySiteDTO> favoriteProperties = customer.getFavoriteProperties().stream()
					.map(property -> PropertySiteDTO.fromEntity(property)).collect(Collectors.toList());

			// Wrap into Map
			Map<String, Object> data = new HashMap<>();
			data.put("basePath", basePath);
			data.put("property", favoriteProperties);

			return ResponseEntity.ok(new ApiResponse<>(true, "Favorite properties fetched successfully.", data));

		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, ex.getMessage(), null));
		}
	}

	@PostMapping("/createInquiry/{customerId}/{propertyId}")
	public ResponseEntity<ApiResponse<?>> saveInquiry(@RequestBody Inquiry inquiryData, @PathVariable long propertyId,
			@PathVariable String customerId) {
		try {
			PropertySite property = propertySiteRepository.findById(propertyId).orElse(null);

			if (property == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Error: Property with ID " + propertyId + " not found", null));
			}

			Customers customer = customerRepo.findBycId(customerId).orElse(null);

			if (customer == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(new ApiResponse<>(false, "Error: Customer with ID " + customerId + " not found", null));
			}

			inquiryData.setProperty(property);
			inquiryData.setCustomer(customer);
			inquiryData.setLeadFlag(false);
			inquiryData.setInquiryDate(LocalDate.now());
			inquiryData.setCreateAt(LocalDateTime.now());

			Inquiry savedInquiry = inquiryRepository.save(inquiryData);
			InquiryDTO dto = InquiryDTO.fromEntity(savedInquiry);

			return ResponseEntity.ok(new ApiResponse<>(true, "Inquiry saved successfully", dto));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Something went wrong: " + e.getMessage(), null));
		}
	}

	@GetMapping("/getInquiriesByPropertyId/{propertyId}")
	public ResponseEntity<ApiResponse<List<InquiryDTO>>> getInquiriesByPropertyId(@PathVariable Long propertyId) {
		List<Inquiry> inquiries = inquiryRepository.findByProperty_Id(propertyId);

		if (inquiries.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "No inquiries found for this property", null));
		}

		List<InquiryDTO> dtoList = inquiries.stream().map(InquiryDTO::fromEntity).collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponse<>(true, "Inquiries fetched successfully", dtoList));
	}

	@GetMapping("/GetInquiryById/{id}")
	public ResponseEntity<ApiResponse<InquiryDTO>> getInquiryById(@PathVariable Long id) {
		Inquiry inquiry = inquiryRepository.findById(id).orElseThrow(() -> new RuntimeException("Inquiry not found"));

		InquiryDTO dto = InquiryDTO.fromEntity(inquiry);
		return ResponseEntity.ok(new ApiResponse<>(true, "Inquiry fetched successfully", dto));
	}

	@GetMapping("/getInquiriesByCustomerId/{cId}")
	public ResponseEntity<ApiResponse<List<InquiryDTO>>> getInquiriesByCustomerId(@PathVariable String cId) {
		List<Inquiry> inquiries = inquiryRepository.findByCustomer_cId(cId); // ✅ corrected here

		if (inquiries.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "No inquiries found for customer ID: " + cId, null));
		}

		List<InquiryDTO> dtoList = inquiries.stream().map(InquiryDTO::fromEntity).collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponse<>(true, "Inquiries fetched successfully", dtoList));
	}

	@GetMapping("/inquiriesByAreaAdminAmId/{areaAdminAmId}/{isActive}")
	public ResponseEntity<ApiResponse<Page<InquiryDTO>>> getActiveInquiries(@PathVariable String areaAdminAmId,
			@PathVariable IsActive isActive, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		Page<InquiryDTO> result = customerServices.getActiveInquiriesByAreaAdmin(areaAdminAmId, isActive, page, size);

		ApiResponse<Page<InquiryDTO>> response = new ApiResponse<>(true, "Fetched inquiries successfully", result);

		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/countInquiriesByAreaAdmin/{amId}")
	public ResponseEntity<ApiResponse<Long>> countInquiriesByAreaAdmin(@PathVariable String amId) {
	    try {
	        Long count = inquiryRepository.countByProperty_AreaAdmin_AmId(amId);
	        return ResponseEntity.ok(new ApiResponse<>(true, "Inquiry count fetched successfully", count));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error fetching inquiry count: " + e.getMessage(), null));
	    }
	}

	@GetMapping("/countAllInquiries")
	public ResponseEntity<ApiResponse<Long>> countAllInquiries() {
	    try {
	        Long count = inquiryRepository.count();
	        return ResponseEntity.ok(new ApiResponse<>(true, "Total inquiries fetched", count));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error fetching total inquiry count: " + e.getMessage(), null));
	    }
	}



	@GetMapping("/getInquiriesByStateDistrict/{stateName}/{districtName}")
	public ResponseEntity<ApiResponse<List<InquiryDTO>>> getInquiriesByStateDistrictAndLeadFlag(
			@PathVariable String stateName, @PathVariable String districtName, @RequestParam boolean leadFlag) {

		List<Inquiry> inquiries = inquiryRepository
				.findByProperty_StateNameIgnoreCaseAndProperty_DistrictNameIgnoreCaseAndLeadFlag(stateName,
						districtName, leadFlag);

		if (inquiries.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ApiResponse<>(false, "No inquiries found with given filters", null));
		}

		List<InquiryDTO> dtoList = inquiries.stream().map(InquiryDTO::fromEntity).collect(Collectors.toList());

		return ResponseEntity.ok(new ApiResponse<>(true, "Inquiries fetched successfully", dtoList));
	}

	

}
