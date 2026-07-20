# Application Handover Response: PropSarthiProject

This document serves as the official response to the **Application Handover Checklist**. It provides all the requested details and statuses regarding the handover of the `PropSarthiProject`.

## Project
- [x] **Project overview shared**: PropSarthi is an enterprise-grade Real Estate and Property Management backend system connecting property buyers, agents, and administrators.
- [x] **Business requirements shared**: Requirements are documented in `PropSarthi_API_Requirements.docx`.
- [x] **Features/modules explained**: Core modules include Authentication & Security, Property & Site Management, Customer Interaction, Lead Management, and System Administration.

## Source Code
- [x] **Latest code pushed to repository**: The latest code has been pushed successfully to the `main` branch.
- [x] **Repository access provided**: Source code is located at `https://github.com/PrajwalAmdare/PropertyProject.git`.
- [x] **Branch strategy explained**: The project uses a simplified branching strategy where active development and stable code are merged into the `main` branch.
- [x] **Code structure explained**: The project strictly follows a layered MVC (Model-View-Controller) architecture using Spring Boot:
  - `com.tushar.controller`: REST APIs
  - `com.tushar.Model`: JPA Entities
  - `com.tushar.repository`: Spring Data JPA DAOs
  - `com.tushar.DTOs`: Data Transfer Objects
  - `com.tushar.services` & `com.tushar.util`: Core business logic

## Documentation
- [x] **Technical documentation shared**: Shared within `PropSarthi_Project_Documentation.md`.
- [x] **API documentation shared**: Available via Swagger UI & Springfox Swagger2 (`v2.7.0`).
  - **Swagger UI:** `http://localhost:8082/PropSarthiProject/swagger-ui.html`
  - **Swagger JSON:** `http://localhost:8082/PropSarthiProject/v2/api-docs`
  - The final generated comprehensive Postman Collection containing all up-to-date APIs has been exported to `D:\Infosai\POSTMAN\Prop Sarthi Project.postman_collection`.
- [x] **Database schema shared**: Handled via Spring Data JPA (`update` mode) for MySQL 5.5+.
- [x] **User guide shared**: General API requirements are in `PropSarthi_API_Requirements.docx`.

## Environment
- [x] **Development environment details**:
  - **Backend**:
    - Language: Java 8 (1.8)
    - Framework: Spring Boot 2.5.4
    - Port: `8082` (Context Path: `/PropSarthiProject`)
    - DB: MySQL 5.5+
  - **Frontend**:
    - Framework: Flutter
    - Language: Dart
    - Font: Poppins
- [ ] **Test/UAT environment details**: Pending specific server allocation.
- [ ] **Production environment details**: Pending specific server allocation.
- [x] **Environment variables documented**: All required properties are in `application.properties`, notably:
  - Database URL: `jdbc:mysql://103.14.99.198:3306/PropSarthiAppDB?serverTimezone=UTC`

## Database
- [ ] **Database backup provided**: Currently relying on live DB at `103.14.99.198:3306/PropSarthiAppDB`. DB SQL export can be provided upon request.
- [x] **Migration scripts shared**: Managed automatically via Spring Hibernate (`spring.jpa.hibernate.ddl-auto=update`).
- [ ] **Seed/sample data shared (if applicable)**: N/A. 

## Deployment
- [x] **Build steps documented**: `mvn clean install` (packaged as a WAR file).
- [x] **Deployment steps documented**: Can be deployed standalone via `java -jar target/PropSarthiProject-0.0.1-SNAPSHOT.war` or by placing the `.war` file in an external Tomcat 9.0.x `webapps/` directory.
- [ ] **Rollback process explained**: To rollback, stop the server and deploy the previously stable version of the `.war` artifact.
- [ ] **CI/CD pipeline explained**: No automated CI/CD pipeline is currently configured.

## Integrations
- [ ] **Email service**: Not specifically detailed in current config.
- [x] **SMS service**: OTP generation logic is implemented (`/SendOTP`, `/VerifyOTPandLogin`).
- [ ] **External APIs**: Uses external database connection.
- [x] **Authentication/SSO**: Uses OTP-based login and Email/Password fallback.

## Access
- [x] **Git access**: Administered via GitHub (`PrajwalAmdare/PropertyProject`).
- [ ] **Server access**: Please reach out for hosting credentials.
- [ ] **Cloud access**: N/A
- [x] **Database access**: Connection string is available in `application.properties`.
- [x] **API keys transferred securely**: All necessary keys are defined in properties.

## Testing
- [x] **Test cases shared**: Example controller tests available (e.g., `src/test/java/com/tushar/controller/PropertySiteControllerTest.java`).
- [ ] **Regression testing explained**: N/A
- [ ] **Critical business flows demonstrated**: Demo can be arranged.

## Known Issues
- [ ] **Open bugs documented**: No critical bugs logged at this time.
- [ ] **Workarounds documented**: N/A
- [ ] **Pending enhancements listed**: N/A

## Knowledge Transfer
- [ ] **Application demo completed**: Pending scheduling.
- [ ] **Q&A session completed**: Pending scheduling.
- [ ] **Recording/shared notes provided (if available)**: N/A

## Support
- [ ] **Support contacts shared**: Please contact the lead developer.
- [ ] **Escalation process explained**: Escalate to the Project Manager.
- [ ] **Support period agreed**: TBD

## Final Sign-off
- [ ] **Documentation verified**: [Approver Name]
- [ ] **Access verified**: [Approver Name]
- [ ] **Deployment verified**: [Approver Name]
- [ ] **Handover accepted**: [Approver Name]
- [ ] **Sign-off completed**: [Approver Name]

---

## Appendix A: Frontend Views (JSP Pages) Detailed Overview
The web application provides an administrative panel rendered via Spring MVC and JSP. Below are all frontend routes mapped in `JSPController`:

| URL Route | View Rendered (JSP) | Description / Purpose |
| :--- | :--- | :--- |
| `/`, `/adminLogin` | `adminLogin.jsp` | The initial login page for system administrators. |
| `/logout` | (Redirects to `/`) | Invalidates the user session and redirects to login. |
| `/index` | `index.jsp` | The main administrative dashboard providing high-level metrics. |
| `/registration` | `registration.jsp` | Page to handle the registration of new administrative staff or users. |
| `/agent` | `agent.jsp` | Administrative view to list, manage, and verify Agent Users (Channel Partners). |
| `/customer` | `customer.jsp` | Administrative view for customer management overview. |
| `/customerData` | `customerData.jsp` | Detailed administrative view to inspect registered Customers data. |
| `/advertisement` | `advertisement.jsp` | Interface to upload and manage promotional banners. |
| `/profile` | `profile.jsp` | The currently logged-in administrator's profile and settings page. |
| `/property` | `property.jsp` | A comprehensive table view to manage all property listings on the platform. |
| `/propertyInquiries` | `propertyInquiries.jsp` | Interface to view inquiries made by customers on specific properties. |
| `/soldProperties` | `soldProperties.jsp` | View containing historical data of properties marked as sold. |
| `/viewproperty` | `viewproperty.jsp` | Detailed single-property inspection page. |
| `/viewagent` | `viewagent.jsp` | Detailed profile view for a specific Agent User. |
| `/viewleads` | `viewleads.jsp` | Dashboard to oversee lead progression, statuses, and agent pipelines. |
| `/pendingAreaMaster` | `pendingAreaMaster.jsp` | Interface for managing pending Location/Area Master approvals. |
| `/propSarthiAreaMaster` | `propSarthiAreaMaster.jsp` | Interface for managing PropSarthi Area Master data. |
| `/viewPendingAreaMaster` | `viewPendingAreaMaster.jsp` | Interface to view pending Area Master records in detail. |
| `/viewPropSarthiAreaMaster`| `viewPropSarthiAreaMaster.jsp` | Detailed view for PropSarthi Area Master records. |
| `/viewenquiry` | `viewenquiry.jsp` | Interface to view direct inquiries made by customers in detail. |

---

## Appendix B: REST API Endpoints Overview
Below is a detailed list of the core REST APIs mapped in the application's controllers.

### 1. `BannerController` (`/api/Banner`)
- **POST `/saveBannerImage`**: Uploads a new promotional banner image.
- **GET `/getAllBannerImages`**: Retrieves a list of all active banners.
- **DELETE `/deleteBannerImage/{id}`**: Deletes a specific banner image by ID.

### 2. `Propertycontroller` (`/api/master`) - Configuration Master APIs
- **GET `/health`**: Health check endpoint for the property service.
- **GET `/PropertyTypeList`**: Returns valid property types (e.g. Residential, Commercial).
- **GET `/AmenitiesList`**: Returns a standardized list of amenities.
- **GET `/AllConstructionStatusList`**: Returns valid construction statuses (e.g. Ready to Move).
- **GET `/FurnishingStatusList`**: Returns valid furnishing statuses.
- **GET `/BHKConfiguration`**: Returns available BHK configurations.

### 3. `PropertySiteController` (`/api/propertieSite`)
- **GET `/states`**: Retrieves all available states.
- **GET `/districts/{stateId}`**: Retrieves districts within a given state.
- **GET `/getAllStatesFromPropertySite`**: Retrieves a distinct list of states from existing property sites.
- **GET `/getDistrictsByStateFromPropertySite/{stateName}`**: Retrieves districts by state name from existing property sites.
- **POST `/createPropertieSite/{amId}`**: Creates a property site for a specific area admin with uploaded files.
- **POST `/save`**: Saves base property details.
- **POST `/uploadImages`**, **`/uploadLayout`**, **`/uploadReraCertificate`**, **`/uploadBrochure`**: Upload specific documents and media for a property.
- **GET `/GetpropertyByStatusStateAndDistrictForDashboard`**: Filters properties based on status, state, and district for the dashboard.
- **GET `/searchPropertyByStatusStateDistrictAndSearchkeywordForDashboard`**: Advanced dashboard property search with a keyword.
- **GET `/filterPropertyByDashboard`**: Specific dashboard property filters.
- **GET `/getPropertiesByAreaAdmin/{areaAdminId}`**: Retrieves properties managed by a specific area admin.
- **GET `/AllProperties`**, **`/list`**: Fetches all property listings.
- **GET `/AllSiteList/isActive/{flag}`**: Fetches property sites based on their active flag.
- **GET `/GetById/{id}`**, **`/details/{propertyId}`**: Fetches full details for a specific property.
- **GET `/countPropertiesByAreaAdmin/{amId}`**, **`/countAllProperties`**, **`/countAllSoldProperties/{status}`**: Provides counts and metrics for dashboard analytics.
- **PUT `/UpdateisActive/{flag}`**: Updates the active status of a property.
- **PUT `/updatePropertyStatus/{Id}`**: Updates general property status.
- **PUT `/markPropertyAsSold/{amId}/{Id}`**: Marks a specific property as sold.
- **PUT `/updatePropertieSite/{amId}/{id}`**: Modifies existing property details including files.
- **DELETE `/deletePropertySite/{id}`**: Deletes a property site listing.

### 4. `LeadsController` (`/api/Leads`)
- **POST `/saveLead`**: Converts an inquiry to a lead.
- **POST `/saveOwnLead`**: Saves a self-generated lead for an agent.
- **GET `/getLeadsByAssingByAndStatus/{assingBy}/{status}`**: Retrieves leads assigned by a user under a specific status.
- **GET `/getLeadsByAreaAdmin`**: Retrieves leads scoped to an area admin.
- **GET `/getLeadsByAgentCpIdAndStatus`**: Retrieves leads scoped to a specific agent and status.
- **GET `/getOwnLeadByAgent`**, **`/getOwnLeadByAreaAdmin`**, **`/getAllOwnLeads`**: Fetches self-generated leads based on role.
- **GET `/countByAgent/{cpId}`**, **`/countByAgentAndStatus`**, **`/countAllLeads`**: Dashboard metrics for leads.
- **PUT `/updateLeadStatus/{leadId}`**: Updates a lead's status in the pipeline.
- **POST `/{leadId}/saveNotes`**: Appends notes/visit details to a specific lead.
- **GET `/notesByLead/{leadId}`**, **`/notesByLeadAndVisitType`**: Retrieves history of notes for a lead.

### 5. `CustomerController` (`/api/Customer`)
- **POST `/sendOtpForRegistration`**, **`/verifyOtpForRegistration`**, **`/SignUp`**: Registration flow for new customers.
- **POST `/SendOTP`**, **`/VerifyOTPandLogin`**: Authentication flow via OTP.
- **PUT `/UpdateCustomer/{pcid}`**: Updates customer profile information.
- **GET `/GetByCId/{cId}`**: Fetches a customer by their unique ID.
- **GET `/CustomersList`**: Retrieves a complete list of customers.
- **POST `/{cId}/favorites/{propertyId}`**, **`DELETE` `/{cId}/favorites/{propertyId}`**, **GET `/{cId}/favorites`**: Manage a customer's favorite properties.
- **POST `/createInquiry/{customerId}/{propertyId}`**: Generates a new inquiry for a property.
- **GET `/getInquiriesByPropertyId/{propertyId}`**, **`/getInquiriesByCustomerId/{cId}`**, **`/GetInquiryById/{id}`**, **`/inquiriesByAreaAdminAmId/{areaAdminAmId}/{isActive}`**, **`/getInquiriesByStateDistrict/{stateName}/{districtName}`**: Search, filter, and fetch inquiries.
- **GET `/countInquiriesByAreaAdmin/{amId}`**, **`/countAllInquiries`**: Analytical counts for inquiries.

### 6. `AreaAdminController` (`/api/AreaAdmin`)
- **POST `/sendOtpForRegistration`**, **`/verifyOtpForRegistration`**, **`/SignUp`**: Registration flow for Area Admins.
- **POST `/SendOTP`**, **`/VerifyOTPandLogin`**: Authentication flow via mobile/OTP.
- **POST `/Login/Email`**: Authentication fallback via Email.

### 7. `imageController` (File serving APIs)
- **GET `/downloadFile/{fileName:.+}`**: Endpoint to download attached files.
- **GET `/file/{fileName:.+}`**: Endpoint to view general files.
- **GET `/images/{fileName:.+}`**: Endpoint to serve property/banner images directly.
