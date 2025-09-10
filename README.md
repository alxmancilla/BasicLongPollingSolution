# Notification System: Spring Boot + MongoDB + AngularJS

## Prerequisites
- Java 17 or newer
- Maven
- MongoDB running on `localhost:27017` (default, or update `backend/src/main/resources/application.properties`)

---

## Backend (Spring Boot)
1. **Build the backend:**
	```
	cd backend
	mvn clean install
	```
2. **Run the backend:**
	```
	mvn spring-boot:run
	```
	The server will start on [http://localhost:8080](http://localhost:8080)

### API Endpoints
- `POST   /notifications/generate?userId=USER&message=MSG` — Generate a notification
- `GET    /notifications/count?userId=USER` — Long poll for unread notification count
- `POST   /notifications/read?userId=USER` — Mark all as read
- `GET    /notifications?userId=USER` — List all notifications

---

## Frontend (AngularJS)
1. **Serve the frontend:**
	- Open a terminal in the `frontend` directory.
	- Run a simple HTTP server (Python 3 example):
	  ```
	  python3 -m http.server 8000
	  ```
	- Open [http://localhost:8000](http://localhost:8000) in your browser.

2. **Usage:**
	- Enter a user ID (default: `testuser`).
	- Click "Generate Test Notification" to create a notification.
	- The unread count will update automatically (long polling).
	- Click "Mark all as read" to clear notifications.

---

## CORS
If accessing the backend from a different host/port, you may need to enable CORS in the backend. Let me know if you need help with this.

---

## Troubleshooting
- Ensure MongoDB is running and accessible.
- If you see CORS errors in the browser, enable CORS in the backend.
