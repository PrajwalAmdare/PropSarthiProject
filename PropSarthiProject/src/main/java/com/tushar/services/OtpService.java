package com.tushar.services;

import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.tushar.util.OtpEntry;

@Service
public class OtpService {

    private final String apiKey = "2686CC2CF606F8";
    private final String senderId = "SPTSMS";
    private final String templateId = "1707166619134631839";
    private final String baseUrl = "https://sms.autobysms.com/app/smsapi/index.php";

 // TTL in milliseconds (e.g., 5 minutes)
    private static final long OTP_TTL = 5 * 60 * 1000;

    // Thread-safe map
    private Map<String, OtpEntry> otpStorage = new ConcurrentHashMap<>();

    public String generateAndSendOtp(String mobileNumber) {
        try {
            String otp = String.format("%04d", new Random().nextInt(10000));
            String message = "Your otp is " + otp + " SELECTIAL";
            String encodedMsg = URLEncoder.encode(message, "UTF-8");

            String fullUrl = baseUrl
                    + "?key=" + apiKey
                    + "&campaign=0"
                    + "&routeid=9"
                    + "&type=text"
                    + "&contacts=" + mobileNumber
                    + "&senderid=" + senderId
                    + "&msg=" + encodedMsg
                    + "&template_id=" + templateId;

            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.getForEntity(fullUrl, String.class);

            if (response.getStatusCode().is2xxSuccessful() &&
                response.getBody() != null && response.getBody().contains("\"status\":\"1\"")) {
                
                // Store OTP with current timestamp
                otpStorage.put(mobileNumber, new OtpEntry(otp, System.currentTimeMillis()));
                return otp;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    public boolean verifyOtp(String mobileNumber, String otp) {
        OtpEntry entry = otpStorage.get(mobileNumber);
        if (entry != null) {
            long currentTime = System.currentTimeMillis();
            if ((currentTime - entry.getTimestamp()) > OTP_TTL) {
                otpStorage.remove(mobileNumber); 
                return false;
            }
            if (entry.getOtp().equals(otp)) {
                otpStorage.remove(mobileNumber); 
                return true;
            }
            return false;
        }

        return false;
    }


}
