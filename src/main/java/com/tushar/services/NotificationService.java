package com.tushar.services;


import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class NotificationService {

 private final FcmService fcmService;

 public NotificationService(FcmService fcmService) {
     this.fcmService = fcmService;
 }

 // 1. Property uploaded (to Area Admin)
 public void notifyPropertyUploaded(String areaAdminToken,
                                    Long propertyId,
                                    String propertyTitle) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "PROPERTY_UPLOADED");
     data.put("propertyId", String.valueOf(propertyId));
     data.put("role", "AREA_ADMIN");

     String title = "New property uploaded";
     String body = propertyTitle + " uploaded in your area";
     fcmService.sendToToken(title, body, areaAdminToken, data);
 }

 // 2. Property sold (to Area Admin)
 public void notifyPropertySold(String areaAdminToken,
                                Long propertyId,
                                String buyerName) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "PROPERTY_SOLD");
     data.put("propertyId", String.valueOf(propertyId));
     data.put("role", "AREA_ADMIN");

     String title = "Property sold";
     String body = "Property " + propertyId + " sold to " + buyerName;
     fcmService.sendToToken(title, body, areaAdminToken, data);
 }

 // 3. Inquiry received on property (to Area Admin)
 public void notifyInquiryReceived(String areaAdminToken,
                                   Long propertyId,
                                   Long inquiryId) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "INQUIRY_RECEIVED");
     data.put("propertyId", String.valueOf(propertyId));
     data.put("inquiryId", String.valueOf(inquiryId));
     data.put("role", "AREA_ADMIN");

     String title = "New inquiry";
     String body = "New inquiry on property " + propertyId;
     fcmService.sendToToken(title, body, areaAdminToken, data);
 }

 // 4. Lead status changed (to Area Admin + Agent)
 public void notifyLeadStatusChanged(String areaAdminToken,
                                     String agentToken,
                                     Long leadId,
                                     String newStatus) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "LEAD_STATUS_CHANGED");
     data.put("leadId", String.valueOf(leadId));
     data.put("status", newStatus);

     String title = "Lead status updated";
     String body = "Lead " + leadId + " status: " + newStatus;

     if (areaAdminToken != null) {
         Map<String, String> adminData = new HashMap<>(data);
         adminData.put("role", "AREA_ADMIN");
         fcmService.sendToToken(title, body, areaAdminToken, adminData);
     }
     if (agentToken != null) {
         Map<String, String> agentData = new HashMap<>(data);
         agentData.put("role", "AGENT");
         fcmService.sendToToken(title, body, agentToken, agentData);
     }
 }

 // 5. Today site visit / call visit (to Area Admin)
 public void notifyTodayVisit(String areaAdminToken,
                              Long visitId,
                              Long leadId,
                              String visitType) throws Exception {
     // visitType = CALL or SITE
     Map<String, String> data = new HashMap<>();
     data.put("type", "VISIT_TODAY");
     data.put("visitType", visitType);  // CALL / SITE
     data.put("visitId", String.valueOf(visitId));
     data.put("leadId", String.valueOf(leadId));
     data.put("role", "AREA_ADMIN");

     String title = "Today " + visitType.toLowerCase() + " visit";
     String body = "Visit scheduled for lead " + leadId;
     fcmService.sendToToken(title, body, areaAdminToken, data);
 }

 // 6. Task assigned to Channel Partner / Agent (by Area Admin)
 public void notifyTaskAssignedToAgent(String agentToken,
                                       Long taskId,
                                       Long leadId,
                                       String taskType) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "TASK_ASSIGNED");
     data.put("taskId", String.valueOf(taskId));
     data.put("leadId", String.valueOf(leadId));
     data.put("taskType", taskType);   // e.g. CALL_VISIT / SITE_VISIT
     data.put("role", "AGENT");

     String title = "New task assigned";
     String body = taskType + " for lead " + leadId;
     fcmService.sendToToken(title, body, agentToken, data);
 }

 // 7. Agent changes visit status (CALL / SITE) – notify Area Admin and Agent both
 public void notifyVisitStatusChanged(String areaAdminToken,
                                      String agentToken,
                                      Long visitId,
                                      String visitType,
                                      String newStatus) throws Exception {
     Map<String, String> data = new HashMap<>();
     data.put("type", "VISIT_STATUS_CHANGED");
     data.put("visitId", String.valueOf(visitId));
     data.put("visitType", visitType); // CALL / SITE
     data.put("status", newStatus);

     String title = "Visit status updated";
     String body = visitType + " visit " + visitId + " status: " + newStatus;

     if (areaAdminToken != null) {
         Map<String, String> adminData = new HashMap<>(data);
         adminData.put("role", "AREA_ADMIN");
         fcmService.sendToToken(title, body, areaAdminToken, adminData);
     }
     if (agentToken != null) {
         Map<String, String> agentData = new HashMap<>(data);
         agentData.put("role", "AGENT");
         fcmService.sendToToken(title, body, agentToken, agentData);
     }
 }
}

