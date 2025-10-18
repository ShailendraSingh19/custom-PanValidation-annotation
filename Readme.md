# 🧾 PAN Validation Service

A **Spring Boot microservice** for validating **Indian PAN (Permanent Account Number)** using a custom annotation and validator.  
This project demonstrates how to implement custom field-level validation, structured request handling, and automated testing in a clean, modular way.

---

## 🚀 Features
- ✅ Custom annotation `@ValidatePAN` for reusable PAN validation.
- 🔍 Regular expression–based validation for format compliance.
- 🧩 Modular structure with controller, model, and validation packages.
- 🧪 Comprehensive unit and integration tests using JUnit 5 and Spring Boot Test.
- 🧱 Ready-to-extend design for integration with other microservices.

---

## 🧰 Tech Stack
- **Java 17+**
- **Spring Boot 3+**
- **Jakarta Validation (Bean Validation API)**
- **JUnit 5**
- **Maven**

# PAN Validation API Documentation

Welcome to the **PAN Validation** API collection. This collection provides endpoints to validate Indian PAN (Permanent Account Number) values. It is designed to help developers integrate PAN validation into their applications easily and efficiently.

---

## Overview
- **Base URL:** `http://localhost:8080`
- **Authentication:** No authentication is required for these endpoints (as per current implementation).
- **Content-Type:** All requests and responses use `application/json`.

---

## Endpoints

### 1. Validate PAN

- **Endpoint:** `/api/users/validate`
- **Method:** `POST`
- **Description:** Validates the provided PAN number and returns whether it is valid.

#### Request
- **Headers:**
  - `Content-Type: application/json`
- **Body:**
  ```json
  {
    "pan": "ABCDE1234E"
  }
  ```
  - `pan` (string, required): The PAN number to validate. Example values: `"ABCDE1234E"`, `"ABCD1234E"`, `"OVIP46815N"`

#### Example Request
```http
POST /api/users/validate HTTP/1.1
Host: localhost:8080
Content-Type: application/json

{
  "pan": "ABCDE1234E"
}
```

#### Response
- **Status Code:** `200 OK`
- **Body:**
  ```
  ✅ Valid PAN: ABCDE1234E
  ```
  - Returns a message indicating the validity of the provided PAN.

#### Example Response
```
✅ Valid PAN: ABCDE1234E
```

---

## Usage Notes
- Ensure the server is running locally on port 8080 before making requests.
- The API currently supports validation for a limited set of PAN values (see example values above).
- Extend or modify the validation logic on the server side as needed for production use.
