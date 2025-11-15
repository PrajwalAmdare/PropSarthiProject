package com.tushar;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

@Configuration
public class FirebaseConfig {

//    @Bean
//    public FirebaseApp initializeFirebase() throws IOException {
//        FileInputStream serviceAccount = new FileInputStream("src/main/resources/busnotification-f2fd6-firebase-adminsdk-fbsvc-5528c5e878.json");
//
//        FirebaseOptions options = FirebaseOptions.builder()
//                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//                .build();
//
//        List<FirebaseApp> firebaseApps = FirebaseApp.getApps();
//        if (firebaseApps.isEmpty()) {
//            return FirebaseApp.initializeApp(options);
//        } else {
//            return firebaseApps.get(0);
//        }
//    }
}
