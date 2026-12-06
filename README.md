# kSynerX CDMS – Product Synchronization System

## 1. Overview

This project implements a product synchronization system between Inventory and CDMS using REST APIs and webhooks

The system supports product creation, updates, and synchronization between two independent services

## 2. Architecture

The project consists of two Spring Boot services:

- **Inventory Service**: Manages product data and sends webhook notifications when products are created or updated
- **CDMS Service**: Receives webhook notifications and synchronizes product data

Each service uses its own PostgreSQL database. The services communicate through REST APIs and webhooks without accessing each other's databases directly

```text
                 REST API / Webhook
+---------------------+  <---------------->  +---------------------+
|  Inventory Service  |                      |     CDMS Service    |
|      Port 8081      |                      |      Port 8080      |
+---------------------+                      +---------------------+
          |                                             |
          v                                             v
+---------------------+                      +---------------------+
|    inventory_db     |                      |       cdms_db       |
|     PostgreSQL      |                      |     PostgreSQL      |
+---------------------+                      +---------------------+
```

## 3. Tech Stack and Open-Source Libraries

- **Java 17**
- **Spring Boot 4.2.0**
- **Spring Data JPA**
- **Spring Web MVC**
- **PostgreSQL 15**
- **Docker & Docker Compose**
- **Lombok**
- **Jackson**
- **Maven**

## 4. How to Run

### Prerequisites

- Docker
- Docker Compose

### Start the Application

```bash
# Create the shared Docker network (first-time setup only)
docker network create kSynerX

# Build and start all services
docker compose up --build -d

# Check running containers
docker compose ps
```

Docker Compose automatically connects PostgreSQL, Inventory, and CDMS containers to the shared `kSynerX` network

### Service URLs

| Service | URL |
|---|---|
| Inventory | http://localhost:8081 |
| CDMS | http://localhost:8080 |
| PostgreSQL | localhost:5432 |

## 5. API Documentation

### Inventory Service

Base URL: `http://localhost:8081`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/products/` | Get all products |
| POST | `/api/v1/products/` | Create a product |
| PUT | `/api/v1/products/{productId}` | Update a product |

### CDMS Service

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/webhooks/products/` | Receive product webhook and synchronize product data |

### Create Product Example

**Request:**

```json
{
  "sku": "SKU-0001",
  "partnerSKU": "PSKU-0001",
  "productName": "Ao thun co rong",
  "assetType": 1,
  "serialType": 0,
  "unitCode": "PCS",
  "unitName": "Cai",
  "color": "Den",
  "size": "L",
  "description": "Ao thun cotton 100%, co tron, form rong",
  "isActive": true,
  "categoryId": "1"
}
```

**Response:**

```json
{
  "code": 200,
  "result": {
    "id": 1,
    "sku": "SKU-0001",
    "partnerSKU": "PSKU-0001",
    "productName": "Ao thun co rong",
    "assetType": 1,
    "serialType": 0,
    "unitCode": "PCS",
    "unitName": "Cai",
    "color": "Den",
    "size": "L",
    "description": "Ao thun cotton 100%, co tron, form rong",
    "isActive": true,
    "categoryId": 1
  }
}
```

### Webhook Integration

When a product is created or updated in Inventory, the Inventory Service sends a POST request to the CDMS webhook endpoint to synchronize product data

## 6. Design Decisions

- **Separate Databases:** Inventory and CDMS use independent databases to maintain service isolation
- **REST API and Webhook:** Services communicate through HTTP requests instead of accessing each other's databases
- **SKU-Based Synchronization:** SKU is used to identify products across services
- **SHA-256 Hashing:** Product data is hashed to detect changes and avoid unnecessary database updates
- **Latest State Synchronization:** CDMS maintains the latest synchronized product state instead of storing every version

## 7. Implementation Status

| Feature | Status |
|---|---|
| Inventory Product API | Implemented |
| Product Creation and Update | Implemented |
| Inventory-to-CDMS Webhook | Implemented |
| Product Synchronization | Implemented |
| Docker Compose Deployment | Implemented |
| Excel Upload | Not Implemented |
| Faker Data Generation | Not Implemented |
| Concurrent Request Testing | Not Implemented |
| Webhook Retry Mechanism | Not Implemented |
| Scheduled Data Synchronization | Not Implemented |

## 8. Database Schema

### CDMS Database (`cdms_db`)

<img width="403" height="409" alt="image" src="https://github.com/user-attachments/assets/ceec9e0b-4018-40f8-9863-b9c9dab57808" />


### Inventory Database (`inventory_db`)

<img width="412" height="407" alt="image" src="https://github.com/user-attachments/assets/6840f01a-4f48-46a1-92ad-92d8ec0862c6" />

