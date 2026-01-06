# Spring Security Practice - API Test Data

## Signup Endpoint Testing

### Base URL
```
http://localhost:8080
```

### Endpoint
```
POST /signup
```

---

## Test Cases with Demo Data

### Test Case 1: Valid User Registration
**Request:**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

**Expected Response (200 OK):**
```json
{
  "id": 1,
  "username": "john_doe",
  "password": "password123"
}
```

---

### Test Case 2: Another User Registration
**Request:**
```json
{
  "username": "jane_smith",
  "password": "securePass@456"
}
```

**Expected Response (200 OK):**
```json
{
  "id": 2,
  "username": "jane_smith",
  "password": "securePass@456"
}
```

---

### Test Case 3: Admin User Registration
**Request:**
```json
{
  "username": "admin_user",
  "password": "adminPassword789"
}
```

**Expected Response (200 OK):**
```json
{
  "id": 3,
  "username": "admin_user",
  "password": "adminPassword789"
}
```

---

### Test Case 4: Test User Registration
**Request:**
```json
{
  "username": "testuser",
  "password": "testPass@123"
}
```

**Expected Response (200 OK):**
```json
{
  "id": 4,
  "username": "testuser",
  "password": "testPass@123"
}
```

---

## Postman Setup Instructions

### Steps:
1. Open Postman
2. Create a new POST request
3. Enter URL: `http://localhost:8080/signup`
4. Go to **Body** tab
5. Select **raw**
6. Change dropdown from "Text" to **JSON**
7. Copy and paste one of the demo JSON requests above
8. Click **Send**

### Example - In Postman:
- **Method:** POST
- **URL:** http://localhost:8080/signup
- **Headers:** 
  - Content-Type: application/json
- **Body (raw JSON):**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```

---

## Authentication for Other Endpoints

For protected endpoints that require authentication (like `/hello` if you add authentication), use **Basic Auth**:

1. Go to **Auth** tab in Postman
2. Select **Basic Auth**
3. Username: `john_doe` (or any registered user)
4. Password: `password123` (the password you registered with)

---

## Notes
- The `/signup` endpoint is **PUBLIC** - no authentication required
- The endpoint accepts POST requests with JSON body containing `username` and `password`
- The API will return the created user object with an auto-generated `id`
- Make sure your Spring Boot application is running on port 8080

