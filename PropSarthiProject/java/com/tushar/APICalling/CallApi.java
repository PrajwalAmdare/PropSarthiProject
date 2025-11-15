package com.tushar.APICalling;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;

import org.json.JSONObject;

import com.tushar.Model.ApiReqResDtls;
import com.tushar.services.ApiReqResDtlsServices;


public class CallApi{

	ApiReqResDtlsServices apiReqResDtlsServices = new ApiReqResDtlsServices();
	
	public String APICaller(String apiUrl,String jsonData,String method,String Cid, String serverName) {
				
				String accessToken = "";
				System.out.println("Cid >"+Cid);
				System.out.println("serverName >"+serverName);
				System.out.println("accessToken >"+accessToken);
		
				String APIresponse  = "";
				
				/*
				String baseUrl   = "https://api.linode.com/v4";
		        String accessToken = "6a1a0ceb63c9fb931a49df960fc132a45ec9829b17587c415ee2ed86f7550242";
		        String apiUrl    = baseUrl+"/account/users";
		        
		        JSONObject json  = new JSONObject();
		        json.put("username", "saurabhingole2");
		        json.put("email", "saurabh2@gmail.com");
		        json.put("restricted", true);
		        
		        String jsonData  = json.toString();; // Replace with your JSON data
		       // String jsonData = "{\"key\":\"value\"}"; // Replace with your JSON data
		        */
				
		        System.out.println("apiUrl: " + apiUrl);
		        System.out.println("accessToken: " + accessToken);
		        System.out.println("jsonData: " + jsonData);

		        try {
		            URL url = new URL(apiUrl);
		            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

		            // Set request method to POST
		            connection.setRequestMethod(method);//POST-GET-PUT-DELETE
		            
		            // Set OAuth2 authorization header
		            connection.setRequestProperty("Authorization", "Bearer " + accessToken);
		            
		            // Set content type
		            connection.setRequestProperty("Content-Type", "application/json");
		            connection.setRequestProperty("Accept", "application/json");

		            // Enable input and output streams
		            connection.setDoOutput(true);

		            // Write JSON data to request body
		            if(jsonData.length() > 2) {
			            try (OutputStream os = connection.getOutputStream()) {
			                byte[] input = jsonData.getBytes("utf-8");
			                os.write(input, 0, input.length);
			            }catch (Exception e) {
			            	System.out.println("1 connection e: " + e);
						}
		            }

		            // Get response
		            int responseCode = connection.getResponseCode();
		            System.out.println("connection: " + connection.getResponseMessage());

		            if (responseCode == HttpURLConnection.HTTP_OK) {
		                try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
		                    String line;
		                    StringBuilder response = new StringBuilder();

		                    while ((line = reader.readLine()) != null) {
		                        response.append(line);
		                    }

		                    System.out.println("Response: " + response.toString());
		                    APIresponse = response.toString();
		                }
		            } else {
		                System.out.println("Request failed with response code: " + responseCode);
//		                try (BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
//		                    String line;
//		                    StringBuilder response = new StringBuilder();
//
//		                    while ((line = reader.readLine()) != null) {
//		                        response.append(line);
//		                    }
//
//		                    System.out.println("Response: " + response.toString());
//		                    APIresponse = response.toString();
//		                }
		            }
		            
		            // Close the connection
		            connection.disconnect();

		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		        
		        ApiReqResDtls dtls=new ApiReqResDtls();
		        dtls.setCid(Cid);
		        dtls.setServer(serverName);
		        dtls.setApiUrl(apiUrl);
		        dtls.setToken(accessToken);
		        dtls.setMethod(method);
		        dtls.setReq(jsonData);
		        dtls.setRes(APIresponse);
		        dtls.setCreateAt(new Date());
		        dtls.setCreatedBy(Cid);
		        dtls.setUpdateAt(new Date());
		        dtls.setUpdatedBy(Cid);
		        
		        apiReqResDtlsServices.addApiDtls(dtls);
		        
		        System.out.println("APIresponse: " + APIresponse);
		        return APIresponse;
		    }
		

}
