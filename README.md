# Employee Management System

A beginner-friendly Employee Management System using Java 17, Spring Boot, HTML/CSS/JavaScript and MongoDB Atlas.

## Features
- Add, view, edit and delete employees
- Dashboard: employee count, department count and average salary
- MongoDB-backed data storage

## Run locally
1. Install Java 17 and Maven.
2. Create a MongoDB Atlas database and copy its connection string.
3. Set environment variables:
   - `MONGODB_URI` = your MongoDB Atlas connection string
   - `MONGODB_DATABASE` = `employee_db`
4. Run: `mvn spring-boot:run`
5. Open `http://localhost:8080`

Do not commit your MongoDB password or connection string to GitHub.

## Deploy on Render
1. Push this folder to a GitHub repository.
2. In Render, choose **New + → Web Service** and connect the repository.
3. Select **Docker** as the runtime.
4. Add environment variables:
   - `MONGODB_URI` = your Atlas connection string
   - `MONGODB_DATABASE` = `employee_db`
5. Click **Deploy**. Render will provide a public `onrender.com` URL.
