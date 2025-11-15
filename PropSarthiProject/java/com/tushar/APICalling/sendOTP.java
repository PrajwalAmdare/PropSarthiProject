package com.tushar.APICalling;

import org.json.JSONObject;


public class sendOTP {
	
	CallApi callApi= new CallApi();
	
	public String sendOTPNow(String mobile,String Cid) {
		String otp = "1234";
		
		try {
			String APIresponse = "";
			String baseUrl   = "https://api.linode.com/v4";
	        String accessToken = "6a1a0ceb63c9fb931a49df960fc132a45ec9829b17587c415ee2ed86f7550242";
	        String apiUrl    = baseUrl+"/account/users";
	        
	        
	        JSONObject json  = new JSONObject();
	        json.put("username", "saurabhingole2");
	        json.put("email", "saurabh2@gmail.com");
	        json.put("restricted", true);
	        
	        System.out.println("json: " + json);
	        
	        String jsonData  	= json.toString();
			//APIresponse			= callApi.APICaller(apiUrl, jsonData, "POST",Cid,"");
			
		} catch (Exception e) {
			System.out.println("User Not found!!!");
		}
		
		return otp;
	}

}
