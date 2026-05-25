package com.tushar.controller;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tushar.DTOs.ApiResponse;
import com.tushar.Model.Admin;
import com.tushar.enumClasses.IsActive;
import com.tushar.repository.AdminRepo;
import com.tushar.util.UrlUtils;

@RestController
@CrossOrigin(origins = "*",allowedHeaders = "*")
@RequestMapping("/api/Admin")
public class AdminController  extends BaseControler{

    private final AdminRepo adminRepo;

    AdminController(AdminRepo adminRepo) {
        this.adminRepo = adminRepo;
    }

	@PostMapping("/SendOTP")
	public ResponseEntity<ApiResponse<String>> sendOTPAPI(@RequestParam("MobileNo") String mobileNo) {
	    try {
	        Admin user = adminRepo.findByMobile(mobileNo);
	        if (user == null) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                    .body(new ApiResponse<>(false, "Invalid Mobile number", mobileNo));
	        }

	        String otp = otpService.generateAndSendOtp(mobileNo);
	        if (otp != null) {
	            user.setLetestOtp(otp);
	            adminRepo.save(user);
	            return ResponseEntity.ok(new ApiResponse<>(true, "OTP sent successfully", mobileNo));
	        } else {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                    .body(new ApiResponse<>(false, "OTP sending failed", mobileNo));
	        }
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Unexpected error: " + e.getMessage(), mobileNo));
	    }
	}

	 
	
	@PostMapping("/VerifyOTPandLogin")
	public ResponseEntity<ApiResponse<Admin>> verifyOTPAndLogin(HttpServletRequest req,
	        @RequestParam("MobileNo") String mobileNo,
	        @RequestParam String otp) {

	    try {
	        String basePath = UrlUtils.getBaseImagePath(req);
	        Admin admin = adminRepo.findByMobile(mobileNo);

	        if (admin == null) {
	            // Explicit rejection if mobile is not registered
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(new ApiResponse<>(false, "Mobile number is not registered", null));
	        }
	        
	        

	        if (!otp.equals(admin.getLetestOtp())) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(new ApiResponse<>(false, "OTP verification failed", null));
	        }

	        admin.setLetestOtp(null);
	        adminRepo.save(admin);
	        return ResponseEntity.ok(new ApiResponse<>(true, "OTP verified", admin));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(new ApiResponse<>(false, "Error verifying OTP: " + e.getMessage(), null));
	    }
	}



    @PostMapping("/Login/Email")
    public ResponseEntity<ApiResponse<Admin>> loginByEmail(@RequestParam String email,
                                                           @RequestParam String password) {
        try {
            Admin a = adminRepo.findByEmail(email);
            if (a != null && a.getPassword().equals(password)) {
                return ResponseEntity.ok(new ApiResponse<>(true, "Login Success", a));
            } else {
                return ResponseEntity.ok(new ApiResponse<>(false, "Invalid Username or Password", null));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Login Error: " + e.getMessage(), null));
        }
    }
    
    
    @PostMapping("/Register")
    public ResponseEntity<ApiResponse<Admin>> registerAdmin(@RequestParam String name,
                                                           @RequestParam String email,
                                                           @RequestParam String mobile,
                                                           @RequestParam String password,
                                                           @RequestParam(required = false) String adminId) {
        try {
            if (adminRepo.findByMobile(mobile) != null) {
                return ResponseEntity.ok(new ApiResponse<>(false, "Mobile number already registered", null));
            }
            if (adminRepo.findByEmail(email) != null) {
                return ResponseEntity.ok(new ApiResponse<>(false, "Email already registered", null));
            }

            Admin admin = new Admin();
            admin.setName(name);
            admin.setEmail(email);
            admin.setMobile(mobile);
            admin.setPassword(password);
            admin.setAdminId(adminId != null ? adminId : "ADM" + System.currentTimeMillis() % 100000);
            admin.setIsActive(IsActive.Y);
            admin.setCreateAt(new Date());

            Admin savedAdmin = adminRepo.save(admin);
            return ResponseEntity.ok(new ApiResponse<>(true, "Registration Success", savedAdmin));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(false, "Registration Error: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/AllUser")
	public ResponseEntity<ApiResponse<List<Admin>>> AllUser(HttpServletRequest req) {
		try {
		//	String basePath = req.getRequestURL().toString().split("/api/Admin/AllUser")[0] + "/images";
			List<Admin> admins = adminRepo.findAllByOrderByIdDesc();

			return ResponseEntity.ok(new ApiResponse<>(true, "Success", admins));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new ApiResponse<>(false, "Error: " + e.getMessage(), null));
		}
	}

}
