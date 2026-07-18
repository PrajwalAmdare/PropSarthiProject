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
  - Language: Java 8 (1.8)
  - Framework: Spring Boot 2.5.4
  - Port: `8082` (Context Path: `/PropSarthiProject`)
  - DB: MySQL 5.5+
- [ ] **Test/UAT environment details**: Pending specific server allocation.
- [ ] **Production environment details**: Pending specific server allocation.
- [x] **Environment variables documented**: All required properties are in `application.properties`, notably:
  - Database URL: `jdbc:mysql://103.14.99.198:3306/PropSarthiAppDB?serverTimezone=UTC`
  - Firebase Key: `fcm.server-key`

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
- [x] **Authentication/SSO**: Uses OTP-based login and Email/Password fallback. Uses Firebase Admin SDK for Push Notifications.

## Access
- [x] **Git access**: Administered via GitHub (`PrajwalAmdare/PropertyProject`).
- [ ] **Server access**: Please reach out for hosting credentials.
- [ ] **Cloud access**: N/A
- [x] **Database access**: Connection string is available in `application.properties`.
- [x] **API keys transferred securely**: FCM Server Key is defined in properties.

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
The web application provides an administrative panel rendered via Spring MVC and JSP. Below are the primary frontend routes mapped in `JSPController`:

| URL Route | View Rendered (JSP) | Description / Purpose |
| :--- | :--- | :--- |
| `/` or `/adminLogin` | `adminLogin.jsp` | The initial login page for system administrators. |
| `/logout` | (Redirects to `/`) | Invalidates the user session and redirects to login. |
| `/index` | `index.jsp` | The main administrative dashboard providing high-level metrics. |
| `/registration` | `registration.jsp` | Page to handle the registration of new administrative staff or users. |
| `/agent` | `agent.jsp` | Administrative view to list, manage, and verify Agent Users (Channel Partners). |
| `/viewagent` | `viewagent.jsp` | Detailed profile view for a specific Agent User. |
| `/customer`, `/customerData` | `customer.jsp`, `customerData.jsp` | Administrative views to manage and inspect registered Customers. |
| `/property` | `property.jsp` | A comprehensive table view to manage all property listings on the platform. |
| `/viewproperty` | `viewproperty.jsp` | Detailed single-property inspection page (images, amenities, pricing). |
| `/soldProperties` | `soldProperties.jsp` | View containing historical data of properties marked as sold. |
| `/propertyInquiries`, `viewenquiry` | `propertyInquiries.jsp`, `viewenquiry.jsp` | Interface to view direct inquiries made by customers on specific properties. |
| `/viewleads` | `viewleads.jsp` | Dashboard to oversee lead progression, statuses, and agent pipelines. |
| `/advertisement` | `advertisement.jsp` | Interface to upload and manage promotional banners for the mobile/web app. |
| `/profile` | `profile.jsp` | The currently logged-in administrator's profile and settings page. |
| `/pendingAreaMaster`, `/propSarthiAreaMaster`, `/viewPendingAreaMaster`, `/viewPropSarthiAreaMaster` | (Various Area Master JSPs) | Interfaces for managing the Location/Area Hierarchy (States, Districts, sub-areas). |

---

## Appendix B: REST API Endpoints Overview
Below is a high-level summary of the core REST APIs powering the mobile/frontend clients. For the absolute full list of endpoints (including all GET parameters and JSON bodies), please import the provided Postman Collection or access the **Swagger UI** at `/PropSarthiProject/swagger-ui.html`.

### 1. `AgentUserController` (`/api/AgentUser`)
- **POST `/sendOtpForRegistration` & `/verifyOtpForRegistration`**: Generates and validates OTPs for new agents.
- **POST `/SignUp`**: Multipart form data endpoint capturing agent details, RERA docs, Aadhar, and Pan card images.
- **POST `/SendOTP` & `/VerifyOTPandLogin`**: Secure mobile login via OTP.
- **POST `/Login/Email`**: Fallback login using email and password.
- **GET `/getAgentsByStatusAndLocation/{status}/{state}/{district}`**: Fetch agents based on active status and geographical region.
- **PUT `/updateAgentDetails`**: Allows an agent to update their profile and uploaded documents.

### 2. `CustomerController` (`/api/Customer`)
- **POST `/SignUp`**: Registers a new customer looking to buy/rent properties.
- **POST `/SendOTP` & `/VerifyOTPandLogin`**: Secure customer login.
- **GET `/AllUser`**: Retrieves a list of all registered customers for admin dashboards.

### 3. `PropertySiteController` (`/api/PropertySite`)
- **POST `/addPropertySite`**: Extensive multipart endpoint allowing Agents/Admins to add new properties along with property photos, layout URLs, and brochures.
- **GET `/getAllPropertySites`**: Fetches all active property listings.
- **GET `/searchPropertySites`**: Advanced filtering endpoint (by location, price range, BHK, and property type).
- **PUT `/updatePropertySite/{id}`**: Modifies existing property details.
- **DELETE `/deletePropertySite/{id}`**: Removes a property from the listings.
- **POST `/{cId}/favorites/{propertyId}`**: Adds a specific property to a customer's favorite list.

### 4. `LeadsController` (`/api/Leads`)
- **POST `/createLead`**: Creates a new lead in the pipeline for an agent.
- **GET `/getLeadsByAgentId/{agentId}`**: Retrieves all active leads assigned to a specific agent.
- **PUT `/updateLeadStatus/{leadId}`**: Moves a lead through the sales pipeline (e.g., Contacted, Interested, Closed).

### 5. `AdminController` & `AreaAdminController` (`/api/Admin`, `/api/AreaAdmin`)
- **POST `/SendOTP` & `/VerifyOTPandLogin`**: Authentication for high-level and regional administrators.
- **GET `/AllUser`**: Global user overview.

### 6. `BannerController` (`/api/Banner`)
- **POST `/addBanner`**: Uploads a new promotional image.
- **GET `/getAllBanners`**: Retrieves a list of active banners to be displayed on the application's homepage.

### 7. Core Configuration Controllers (`Propertycontroller`)
- **GET `/PropertyTypeList`**: Returns valid property types (Residential, Commercial, etc.).
- **GET `/AmenitiesList`**: Returns a standardized list of amenities for property tagging.
- **GET `/AllConstructionStatusList`**: Returns valid statuses (Ready to Move, Under Construction).
