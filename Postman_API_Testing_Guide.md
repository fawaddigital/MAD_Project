# ML Explorer - Web Services & Postman API Testing Guide

This guide documents the REST API Web Services integration for **ML Explorer** (Assignment 4, Step 2).

---

## 🌐 API Overview

The ML Explorer application connects to RESTful Web Services for fetching online machine learning articles and publishing user-created topics.

- **Base URL:** `https://jsonplaceholder.typicode.com`
- **Protocol:** HTTPS
- **Data Format:** JSON (`application/json`)

---

## 🧪 Postman API Endpoints & Test Suite

### 1. GET: Fetch Online ML Topics / Articles
- **HTTP Method:** `GET`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts?_limit=5`
- **Headers:**
  - `Accept`: `application/json`
- **Expected Status Code:** `200 OK`
- **Sample Response Payload:**
```json
[
  {
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto"
  },
  {
    "userId": 1,
    "id": 2,
    "title": "qui est esse",
    "body": "est rerum tempore vitae sequi sint nihil reprehenderit dolor beatae ea dolores neque fugiat blanditiis voluptate porro vel nihil molestiae ut reiciendis qui"
  }
]
```

---

### 2. POST: Publish New ML Topic / Article
- **HTTP Method:** `POST`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts`
- **Headers:**
  - `Content-Type`: `application/json`
  - `Accept`: `application/json`
- **Sample Request Body:**
```json
{
  "title": "Introduction to Convolutional Neural Networks",
  "category": "Deep Learning",
  "body": "Convolutional Neural Networks (CNNs) are specialized deep learning architectures for grid-like data processing.",
  "userId": 1
}
```
- **Expected Status Code:** `201 Created`
- **Sample Response Payload:**
```json
{
  "title": "Introduction to Convolutional Neural Networks",
  "category": "Deep Learning",
  "body": "Convolutional Neural Networks (CNNs) are specialized deep learning architectures for grid-like data processing.",
  "userId": 1,
  "id": 101
}
```

---

### 3. GET: Fetch Single Topic Details by ID
- **HTTP Method:** `GET`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts/1`
- **Headers:**
  - `Accept`: `application/json`
- **Expected Status Code:** `200 OK`

---

### 4. PUT: Update Existing ML Topic
- **HTTP Method:** `PUT`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts/1`
- **Headers:**
  - `Content-Type`: `application/json`
- **Sample Request Body:**
```json
{
  "id": 1,
  "title": "Updated Supervised Learning Guide",
  "body": "Updated content detailing regression and classification algorithms.",
  "userId": 1
}
```
- **Expected Status Code:** `200 OK`

---

### 5. DELETE: Remove ML Topic
- **HTTP Method:** `DELETE`
- **Endpoint URL:** `https://jsonplaceholder.typicode.com/posts/1`
- **Expected Status Code:** `200 OK`

---

## 🚀 How to Import & Run in Postman

1. Open **Postman**.
2. Click **Import** in the top-left corner.
3. Select the `ML_Explorer_Postman_Collection.json` file located in the root folder of this project.
4. Click **Run Collection** to execute all GET, POST, PUT, and DELETE API test cases automatically.
