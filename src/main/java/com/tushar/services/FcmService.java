package com.tushar.services;

import com.google.firebase.messaging.AndroidConfig;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class FcmService {

 public String sendToToken(String title,
                           String body,
                           String token,
                           Map<String, String> data) throws Exception {

     Notification notification = Notification.builder()
             .setTitle(title)
             .setBody(body)
             .build();

     AndroidConfig androidConfig = AndroidConfig.builder()
             .setPriority(AndroidConfig.Priority.HIGH)
             .build();

     Message.Builder builder = Message.builder()
             .setToken(token)
             .setNotification(notification)
             .setAndroidConfig(androidConfig);

     if (data != null && !data.isEmpty()) {
         builder.putAllData(data);        // custom keys for app logic
     }

     Message message = builder.build();
     return FirebaseMessaging.getInstance().send(message);   // returns messageId
 }
}
