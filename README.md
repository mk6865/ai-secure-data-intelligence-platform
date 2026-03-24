# AI Secure Data Intelligence Platform

AI Secure Data Intelligence Platform is a Spring Boot based hackathon project that analyzes text and log files to detect sensitive information, risky patterns, and security-related issues. It helps identify exposed confidential data such as email addresses, phone numbers, passwords, API keys, tokens, and suspicious log events, then generates risk scores, insights, and masked output.

## Problem Statement

Sensitive information is often accidentally exposed in raw text, application logs, debug files, and system outputs. Manually reviewing such data is time-consuming and error-prone. This project provides a simple platform to upload or paste content, automatically detect sensitive patterns, and generate actionable security insights.

## Solution

This project provides a web-based platform where users can:

- Paste text content for direct analysis
- Upload `.txt` and `.log` files
- Detect sensitive and risky data patterns
- View findings with risk details
- Generate masked content output
- Get a final risk score, risk level, and recommended action

## Features

- Analyze raw text input
- Upload and analyze `.txt` and `.log` files
- Detect:
    - Email addresses
    - Phone numbers
    - Passwords
    - API keys
    - Access tokens
    - Suspicious IP addresses
    - Failed login attempts
    - Debug leaks
    - Stack traces
- Risk scoring engine
- Risk level classification
- Masking of sensitive values
- Basic policy decision support
- AI-style security insights
- Simple responsive frontend
- Swagger UI for API testing

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- HTML
- CSS
- JavaScript
- Maven
- Swagger / OpenAPI

## Architecture Overview

The application follows a layered architecture:

### Controller Layer

Handles HTTP requests from frontend and API clients.

### DTO Layer

Transfers request and response data between frontend and backend.

### Service Layer

Implements business logic for analysis, detection, parsing, risk evaluation, policy decisions, and insight generation.

### Utility Layer

Contains helper classes for regex matching, masking, validation, and scoring.

### Frontend Layer

Provides a simple user interface for text analysis and file upload.

## Workflow

1. User enters text or uploads a file
2. Backend validates input
3. File or text content is parsed
4. Sensitive data patterns are detected
5. Risk score is calculated
6. Risk level and action are generated
7. Sensitive values are masked
8. Insights are returned to the UI

## How to Run

### Prerequisites

- Java 21
- Maven
- IntelliJ IDEA or any Java IDE

### Steps

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Make sure Java 21 is configured
4. Install Maven dependencies
5. Run the Spring Boot application
6. Open browser and visit:

`http://localhost:8080/`

### Swagger UI

`http://localhost:8080/swagger-ui/index.html`

## API Endpoints

### Analyze Text

**POST** `/api/analyze/text`

### Analyze File

**POST** `/api/analyze/file`


## Supported File Types

- `.txt`
- `.log`

## Sample Input

```text
email=test@gmail.com
password=Demo@123
api_key=sk-demo-12345
failed login from 192.168.1.10

## Project Structure

```text
ai-secure-data-intelligence-platform/
├── .mvn/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/momin/secureai/
│       │       ├── AiSecureDataIntelligencePlatformApplication.java
│       │       ├── config/
│       │       │   └── WebConfig.java
│       │       ├── controller/
│       │       │   ├── AnalysisController.java
│       │       │   └── ViewController.java
│       │       ├── dto/
│       │       │   ├── request/
│       │       │   │   ├── AnalyzeOptionsDto.java
│       │       │   │   └── AnalyzeTextRequest.java
│       │       │   └── response/
│       │       │       ├── AnalyzeResponse.java
│       │       │       ├── FindingDto.java
│       │       │       └── RiskSummaryDto.java
│       │       ├── enums/
│       │       │   ├── ActionType.java
│       │       │   ├── FindingType.java
│       │       │   ├── InputType.java
│       │       │   └── RiskLevel.java
│       │       ├── exception/
│       │       │   ├── AnalysisException.java
│       │       │   ├── GlobalExceptionHandler.java
│       │       │   └── InvalidFileException.java
│       │       ├── service/
│       │       │   ├── AnalysisService.java
│       │       │   ├── DetectionService.java
│       │       │   ├── FileParserService.java
│       │       │   ├── InsightService.java
│       │       │   ├── LogAnalyzerService.java
│       │       │   ├── PolicyEngineService.java
│       │       │   ├── RiskEngineService.java
│       │       │   └── Impl/
│       │       │       ├── AnalysisServiceImpl.java
│       │       │       ├── DetectionServiceImpl.java
│       │       │       ├── FileParserServiceImpl.java
│       │       │       ├── InsightServiceImpl.java
│       │       │       ├── LogAnalyzerServiceImpl.java
│       │       │       ├── PolicyEngineServiceImpl.java
│       │       │       └── RiskEngineServiceImpl.java
│       │       └── util/
│       │           ├── FileValidationUtil.java
│       │           ├── MaskingUtil.java
│       │           ├── RegexPatterns.java
│       │           └── RiskScoreUtil.java
│       └── resources/
│           ├── static/
│           │   ├── app.js
│           │   └── style.css
│           ├── templates/
│           │   └── index.html
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md





##  Summary
This application evaluates content and provides a detailed risk assessment report with actionable insights.

### Features
- **Content type detection**
- **Risk score calculation**
- **Risk level classification**
- **Recommended actions**
- **Findings list**
- **Insights generation**
- **Masked content display**

### 🚀 Future Improvements
- PDF and DOCX support  
- Database integration  
- User authentication  
- Dashboard analytics  
- AI‑enhanced risk explanation  

---

## 👨‍💻 Author
**Momin Khan**


---

## 📝 Submission Notes
This project was developed as part of a **hackathon submission** for the **Software Intern hiring process**.  
The repository includes:
- Source code  
- Frontend  
- Backend  
- Setup details required for evaluation  