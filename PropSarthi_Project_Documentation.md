# PropSarthi Project - Comprehensive Technical Documentation

## 1. Project Overview
**Project Name:** PropSarthiProject  
**Description:** PropSarthi is an enterprise-grade Real Estate and Property Management backend system. It serves as a highly scalable centralized platform connecting property buyers/customers, real estate agents (Channel Partners), and administrators. The application handles property listings, robust lead management, secure user inquiries, and hierarchical location-based property searches.

## 2. Comprehensive Technology Stack & Dependencies
The application is built using a modern Java-based enterprise stack. Below are the specific technologies, libraries, and their exact versions used in the project:

### 2.1. Core Framework & Language
- **Programming Language:** Java 8 (1.8)
- **Core Framework:** Spring Boot 2.5.4
- **Build Tool:** Maven (3.x+)
- **Packaging:** WAR (Web Application Archive) - Configured for deployment on standalone Servlet Containers.

### 2.2. Web & Server Technologies
- **Web Layer:** Spring Web MVC (Part of Spring Boot 2.5.4)
- **Embedded Web Server:** Apache Tomcat Embedded (v9.0.x series, bundled with Spring Boot 2.5.4)
- **View Rendering Engine:** JSP (JavaServer Pages) using Tomcat Embed Jasper (`tomcat-embed-jasper`)
- **JSON Processing:** `org.json` Library (Version: `20171018`)
- **File Upload Handling:** Apache Commons FileUpload (Version: `1.3.3`)

### 2.3. Data Access & Database
- **Database:** MySQL 5.5+ (Development Database Name: `PropSarthiAppDB`)
- **Data Access:** Spring Data JPA / Hibernate (Part of Spring Boot 2.5.4)
- **Database Driver:** MySQL Connector/J (`mysql-connector-java`)

### 2.4. Third-Party Integrations & Libraries
- **Push Notifications (FCM):** Firebase Admin SDK (Version: `9.2.0`) - Used for sending mobile and web push notifications securely.
- **API Documentation & Testing:** Swagger UI & Springfox Swagger2 (Version: `2.7.0`)
- **Data Export/Import:** Apache POI OOXML (Version: `4.1.2`) - Used for handling complex Excel and MS Office document data parsing and generation.
- **Validation:** Spring Boot Starter Validation - JSR-380 bean validation.

## 3. Application Architecture
The project strictly follows a layered MVC (Model-View-Controller) architecture pattern:
- **Controllers (`com.tushar.controller`):** Define the application routing and expose RESTful APIs for mobile and frontend clients.
- **Models/Entities (`com.tushar.Model`):** Represent the database schema using standard JPA annotations (e.g., `PropertySite`, `Customer`, `AgentUser`, `Lead`).
- **Repositories (`com.tushar.repository`):** Data Access Objects (DAOs) that extend Spring Data JPA interfaces (`JpaRepository`) for standardized CRUD operations.
- **DTOs (`com.tushar.DTOs`):** Data Transfer Objects used to structure and securely pass data between the client and server layers.
- **Services/Utils (`com.tushar.services`, `com.tushar.util`):** House the core business logic, third-party API configurations, and custom utility helper methods.

## 4. Key User Roles & Privileges
The system is designed with a role-based hierarchical access structure:
1. **Super Admin:** The ultimate overseer of the platform. Manages all user types, oversees properties, and configures application-wide settings (e.g., dynamic banner images).
2. **Area Admin:** Regional administrators responsible for overseeing operations, managing agents, and tracking property activity within specific geographical States and Districts.
3. **Agent User (Channel Partner):** Real estate professionals who list properties, aggressively manage their leads, and handle incoming customer inquiries.
4. **Customer:** End-users searching to buy or rent properties. They can filter properties, bookmark favorites, and submit direct inquiries to assigned agents.

## 5. Core Modules & Features Overview

### 5.1. Authentication & Security
- **OTP-Based Registration/Login:** Secure mobile-first login flow utilizing OTP generation and verification for all user types (`/SendOTP`, `/VerifyOTPandLogin`).
- **Standard Email Login:** Traditional email and password-based authentication fallback (`/Login/Email`).
- **Role-Specific Sign Up:** Dedicated and validated registration endpoints for Customers, Agents, and Area Admins.

### 5.2. Property & Site Management (`PropertySiteController`)
- **Extensive Property Details:** Agents and Admins can register property sites with detailed metadata (pricing, area dimensions, amenities, coordinates).
- **Multipart Image Uploads:** Robust support for multipart file uploads to attach multiple images to properties. Files are persisted locally in the server's file system (`${user.home}/uploads/propertiesImages/`).
- **Advanced Search & Filtering:** Granular APIs to search and filter properties based on precise locations (State, District) and availability status.

### 5.3. Customer Interaction & Engagement
- **Favorites Mechanism:** Customers can bookmark or un-bookmark properties to their personal favorites list (`/{cId}/favorites/{propertyId}`).
- **Direct Inquiries:** Customers can generate structured inquiries for specific properties linking directly to the listing agent (`/createInquiry/{customerId}/{propertyId}`).

### 5.4. Lead & Pipeline Management (`LeadsController`)
- Agents can meticulously track potential buyers.
- The system supports capturing newly generated leads, tracking lead engagement statuses, and providing a comprehensive sales pipeline overview.

### 5.5. System Administration Features
- **Dynamic Banner Management (`BannerController`):** Upload, retrieve, and delete promotional banner images displayed on the mobile/frontend dashboards.
- **User Auditing & Management:** Securely view, count, modify details, and suspend/delete users based on their roles and activity status (Active/Inactive).
- **Location Hierarchy Management:** Retrieve normalized location data structuring properties and admins across States and Districts.

## 6. Server & Environment Configuration
Below are the critical properties configured within `application.properties` to govern the server environment.

### 6.1. Web Server Details
- **Embedded Server Port:** `8082` (Can be overridden by external Servlet containers).
- **Context Path:** `/PropSarthiProject` (All API endpoints are prefixed with this).
- **Max Parameter Count:** `10000` (Extended to handle large form submissions).
- **Binding Address:** `0.0.0.0` (Accepts connections from any IP).

### 6.2. Database Connection
- **JDBC URL:** `jdbc:mysql://103.14.99.198:3306/PropSarthiAppDB?serverTimezone=UTC`
- **Driver Class:** `com.mysql.cj.jdbc.Driver`
- **Hibernate Dialect:** `org.hibernate.dialect.MySQL55Dialect`
- **DDL Auto Behavior:** `update` (Schema is automatically updated and validated based on entity models during server startup).

### 6.3. File Upload & Storage Constraints
- **Multipart Enabled:** `true`
- **File Size Threshold:** `2KB`
- **Maximum File Size per Upload:** `200MB`
- **Maximum Request Size per Upload:** `215MB`
- **Physical Storage Path:** `${user.home}/uploads/propertiesImages/` (Defaults to the user directory where the application is run).

### 6.4. Push Notification Server Configuration
- **Firebase Cloud Messaging (FCM):** Configured using the specific `fcm.server-key` for delivering real-time, cross-platform (Android/iOS/Web) Push Notifications to clients.

## 7. Deployment & Hosting Instructions
Because the application is packaged as a `.war` file, it can be deployed via the embedded Tomcat server or hosted on an external enterprise Servlet container.

### Option A: Standalone Deployment (Using Embedded Tomcat)
1. Ensure **Java 8 (JRE/JDK 1.8)** is installed on the target machine.
2. Build the project using Maven: `mvn clean install` or `./mvnw clean install`.
3. Locate the generated archive in the `target/` directory (e.g., `PropSarthiProject-0.0.1-SNAPSHOT.war`).
4. Execute the archive directly from the command line: 
   ```bash
   java -jar target/PropSarthiProject-0.0.1-SNAPSHOT.war
   ```
5. The application will initialize and run on `http://localhost:8082/PropSarthiProject`.

### Option B: External Servlet Container Deployment
1. Ensure **Apache Tomcat 9.0.x** (or equivalent Java EE Web Profile server) is installed.
2. Ensure **Java 8** is configured for the Tomcat server.
3. Build the project using Maven: `mvn clean package`.
4. Copy the generated `PropSarthiProject-0.0.1-SNAPSHOT.war` from the `target/` directory to Tomcat's `webapps/` directory. 
5. *(Optional)* Rename the file to `PropSarthiProject.war` to match the exact context path.
6. Start the Tomcat server. The container will automatically extract and deploy the application.

### Important Pre-deployment Checklist:
- **Database Availability:** Ensure the MySQL server (`103.14.99.198:3306`) is accessible from the deployment host and credentials are correct.
- **Directory Permissions:** The application requires read/write access to `${user.home}/uploads/propertiesImages/`. Ensure the OS user running the application has adequate permissions.
- **Firebase Key Validity:** Verify that the `fcm.server-key` in `application.properties` is current and matches the production Firebase project.
