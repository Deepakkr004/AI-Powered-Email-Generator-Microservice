# 📧 AI-Powered Email Generator Microservice

## 📋 Project Overview

This project is a Spring Boot microservice designed to automate the creation of professional email drafts. By leveraging Generative AI (Groq API / Llama-3), it transforms simple user inputs into polished, context-aware emails. The service is optimized for speed, reliability, and ease of use.

## 🚀 Key Features

- **Smart Tone Adjustment:** Dynamically adjusts the email style (e.g., "Professional," "Friendly," "Urgent") based on user input.
- **High-Speed Generation:** Uses the Groq Llama-3 model for near-instant responses (typically <1 second).
- **Performance Metrics:** Returns `timeTakenMs` with every response to monitor API latency.
- **Robust Error Handling:** Includes graceful error management for API connectivity issues.

## 🛠️ Tech Stack

- **Backend Framework:** Java 17 + Spring Boot 3.4.1
- **Build Tool:** Maven
- **AI Engine:** Llama-3.3-70b-versatile (via Groq API)
- **HTTP Client:** `RestTemplate` for external API communication
- **Tools:** VS Code, Postman

---

## ⚙️ Setup & Installation

### 1. Prerequisites

Ensure you have the following installed:

- Java Development Kit (JDK) 17 or higher
- Maven (or use the included `mvnw` wrapper)

### 2. Configure API Key

1.  Navigate to `src/main/resources/application.properties`.
2.  Add your Groq API key:
    ```properties
    groq.api.key=YOUR_ACTUAL_API_KEY_HERE
    ```

### 3. Run the Application

Open a terminal in the project root and run:

```bash
./mvnw spring-boot:run
```
