# Client Migration Tool

This repository contains both the **backend** and **frontend** for the Client Migration Tool, a full-stack application for migrating clients from a legacy system to a new platform.

---

## Project Structure

- **backend/** — Spring Boot REST API for client migration logic and data handling
- **frontend/** — Vue 3 + Vuetify dashboard for managing and visualizing client migrations

---

## Quick Start

### Prerequisites
- Java 17+ and Maven (for backend)
- Node.js 16+ and npm (for frontend)

### 1. Start the Backend
```sh
cd backend
./mvnw spring-boot:run
```
- API docs available at: `http://localhost:8080/swagger-ui.html`

### 2. Start the Frontend
```sh
cd frontend
npm install
npm run dev
```
- App available at: `http://localhost:3000`

---

## Features
- List, search, and migrate clients
- Real-time dashboard with migration stats
- Prevents duplicate migrations
- RESTful API with Swagger UI
- Modern, responsive UI

---

## Documentation
- See `backend/README.md` for backend details (API, architecture, testing)
- See `frontend/README.md` for frontend usage and structure

---

© 2025 Client Migration Tool  
By: Gutu Daniel
