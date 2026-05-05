package com.tushar.services;

import org.springframework.stereotype.Service;

import com.tushar.Model.ApiReqResDtls;

@Service
public class ApiReqResDtlsServices extends BaseServices{

	public void addApiDtls(ApiReqResDtls apiReqResDtls) {
		apiReqResDtlsRepo.save(apiReqResDtls);
	}
}
