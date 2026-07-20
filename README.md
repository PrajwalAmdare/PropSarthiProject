# PropSarthi Project

## Overview
PropSarthi is an enterprise-grade Real Estate and Property Management backend system. It serves as a highly scalable centralized platform connecting property buyers/customers, real estate agents (Channel Partners), and administrators. The application handles property listings, robust lead management, secure user inquiries, and hierarchical location-based property searches.

## Tech Stack
* **Language:** Java 8 (1.8)
* **Framework:** Spring Boot 2.5.4
* **Database:** MySQL 5.5+
* **Build Tool:** Maven
* **Web Server:** Embedded Apache Tomcat 9.0.x
* **Push Notifications:** Firebase Admin SDK 9.2.0

## Key Features
* **Role-Based Access Control:** Distinct roles for Super Admin, Area Admin, Agent User, and Customer.
* **Authentication:** Secure mobile-first OTP-based login and standard email login.
* **Property Management:** Advanced property listings with support for multipart image uploads.
* **Lead & Pipeline Management:** Robust tracking of potential buyers and lead engagement.
* **Customer Interaction:** Favorites mechanism, bookmarks, and direct inquiries.

## Prerequisites
* Java 8 (JDK/JRE 1.8) installed on the target machine.
* Maven installed.
* MySQL Server configured and running.

## Installation & Running

### Using Maven (Embedded Tomcat)
1. Clone the repository and navigate to the project root directory.
2. Build the project using Maven:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   java -jar target/PropSarthiProject-0.0.1-SNAPSHOT.war
   ```
4. The application will be accessible at `http://localhost:8082/PropSarthiProject`.

### Deployment to External Tomcat
1. Build the project using `mvn clean package`.
2. Copy the generated `.war` file from the `target/` directory to your Tomcat server's `webapps/` directory.
3. Start the Tomcat server.

## API Documentation
Once the application is running, the API documentation is available via Swagger UI. The project also includes a `swagger.json` file in the root directory detailing all the endpoints.
