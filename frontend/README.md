# Client Migration Dashboard - Frontend

This is the frontend for the Client Migration tool, built with Vue 3, Vuetify, and Vite. It allows you to view, search, and migrate clients from a legacy system to a new platform, and provides real-time dashboard statistics.

## Features
- View legacy and migrated clients in modern Vuetify data tables
- Migrate single or multiple clients with progress feedback
- Dashboard with live stats: total, pending, migrated, and completion rate
- Search, filter, and export migrated clients
- Responsive and accessible UI

## Project Setup

### Prerequisites
- Node.js (v16+ recommended)
- npm
- Backend API running (Spring Boot, see backend/README.md)

### Install dependencies
```sh
npm install
```

### Start the development server
```sh
npm run dev
```
The app will be available at http://localhost:3000

### API Endpoints (expected from backend)
- `GET /api/legacy/clients` — List all legacy clients
- `POST /api/migrate/{id}` — Migrate a client
- `GET /api/new/clients` — List all migrated clients

## Technical Choices
- **Vue 3** for modern, reactive UI
- **Vuetify 3** for Material Design components
- **Vite** for fast development and HMR
- **Axios** for API requests
- **Lodash** for utility functions (debounce, etc.)

## Folder Structure
- `src/` — Main source code
	- `components/` — UI components (tables, dashboard)
	- `services/api.js` — API abstraction
	- `App.vue` — Main app shell
	- `main.js` — App entry and Vuetify setup

## How it Works
- The dashboard fetches all legacy clients and computes stats based on their `migrated` status.
- Migration actions update both the backend and the UI in real time.
- All stats are derived from the legacy clients list to avoid double-counting.

## Notes
- This project is frontend only. You must run the backend API separately for full functionality.
- For backend setup, see the `/backend` folder (not included here).

---
© 2025 Client Migration Tool
By: Gutu Daniel 