package com.tushar.services;

import org.springframework.beans.factory.annotation.Autowired;

import com.tushar.repository.AddNotesRepo;
import com.tushar.repository.AdminRepo;
import com.tushar.repository.AgentUserRepo;
import com.tushar.repository.ApiReqResDtlsRepo;
import com.tushar.repository.AreaAdminRepo;
import com.tushar.repository.BannerRepo;
import com.tushar.repository.CustomerRepo;
import com.tushar.repository.InquiryRepository;
import com.tushar.repository.LeadsRepo;
import com.tushar.repository.PropertyRepository;
import com.tushar.repository.PropertySiteRepository;

public class BaseServices {
	
	
	
    @Autowired	AdminServices adminServices;
	
	@Autowired	AgentUserService agentUserService;
	
	@Autowired	ApiReqResDtlsServices apiReqResDtlsServices;
	
	@Autowired	AreaAdminServices areaAdminServices;
	
	@Autowired	CustomerServices customerServices;
	
	@Autowired	LeadHistoryServices leadHistoryServices;
	
	@Autowired	PropertySiteService propertySiteService;
	
	@Autowired BannerService bannerService;
	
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
	
	@Autowired InquiryRepository inquiryRepository;

}
