package com.tushar.controller;

import org.springframework.beans.factory.annotation.Autowired;

import com.tushar.repository.AddNotesRepo;
import com.tushar.repository.AddOwnLeadRepository;
import com.tushar.repository.AdminRepo;
import com.tushar.repository.AgentUserRepo;
import com.tushar.repository.ApiReqResDtlsRepo;
import com.tushar.repository.AreaAdminRepo;
import com.tushar.repository.BannerRepo;
import com.tushar.repository.CustomerRepo;
import com.tushar.repository.InquiryRepository;
import com.tushar.repository.LeadsRepo;
import com.tushar.repository.OTPRepo;
import com.tushar.repository.PropertyRepository;
import com.tushar.repository.PropertySiteRepository;
import com.tushar.repository.StateDistrictRepository;
import com.tushar.repository.StateRepository;
import com.tushar.services.AdminServices;
import com.tushar.services.AgentUserService;
import com.tushar.services.ApiReqResDtlsServices;
import com.tushar.services.AreaAdminServices;
import com.tushar.services.BannerService;
import com.tushar.services.CustomerServices;
import com.tushar.services.LeadHistoryServices;
import com.tushar.services.NotificationService;
import com.tushar.services.OtpService;
import com.tushar.services.PropertySiteService;

public class BaseControler {
	

	@Autowired  NotificationService notificationService;   
	
    @Autowired	AdminServices adminServices;
	
	@Autowired	AgentUserService agentUserService;
	
	@Autowired	ApiReqResDtlsServices apiReqResDtlsServices;
	
	@Autowired	AreaAdminServices areaAdminServices;
	
	@Autowired	CustomerServices customerServices;
	
	@Autowired	LeadHistoryServices leadHistoryServices;
	
	@Autowired	PropertySiteService propertySiteService;
	
	@Autowired BannerService bannerService;
	
	@Autowired OtpService otpService;
	
	@Autowired	AdminRepo adminRepo;
	
	@Autowired  AgentUserRepo agentUserRepo;
	
	@Autowired 	ApiReqResDtlsRepo apiReqResDtlsRepo;
	
	@Autowired	AreaAdminRepo areaAdminRepo;
	
	@Autowired	CustomerRepo customerRepo;
	
	@Autowired	com.tushar.services.FileStorageService fileStorageService;
	
	@Autowired	AddNotesRepo addNotesRepo;
	
	@Autowired	LeadsRepo leadsRepo;

	@Autowired	PropertyRepository propertyRepository;
	
	@Autowired	PropertySiteRepository propertySiteRepository;
		
	@Autowired BannerRepo bannerRepo;
	
	@Autowired OTPRepo otpRepo;
	
	@Autowired StateRepository stateRepository;
	
	@Autowired StateDistrictRepository stateDistrictRepository;
	
	@Autowired InquiryRepository  inquiryRepository;
	
	@Autowired AddOwnLeadRepository addOwnLeadRepository;
}
