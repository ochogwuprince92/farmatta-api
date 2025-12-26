# Farmatta - Agricultural Marketplace

## Overview
Farmatta is a full-stack agricultural marketplace platform connecting farmers and buyers. Built with Spring Boot backend and Next.js frontend.

## Tech Stack

### Backend
- Java 21
- Spring Boot 4.0.1
- Spring Security with JWT
- PostgreSQL Database
- JPA/Hibernate
- Swagger/OpenAPI Documentation
- Maven

### Frontend
- Next.js 14
- TypeScript
- Tailwind CSS
- Axios for API calls
- Responsive Design

## Features
- User Authentication (Login/Register)
- Role-based Access (Farmer/Buyer)
- Crop Management
- Land Plot Management
- Marketplace Listings
- Transaction Tracking
- RESTful API with Swagger Documentation

## Quick Start

### Prerequisites
- Java 21+
- Node.js 18+
- PostgreSQL 16+
- Maven 3.8+

### Backend Setup
1. Clone repository
2. Create PostgreSQL database `farmatta`
3. Configure database in `src/main/resources/application.yml`
4. Run backend:
   ```bash
   cd farmatta-api
   mvn spring-boot:run
   ```
5. Access Swagger UI: http://localhost:8080/swagger-ui/index.html

### Frontend Setup
1. Navigate to frontend directory:
   ```bash
   cd farmatta-web
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Run development server:
   ```bash
   npm run dev
   ```
4. Access frontend: http://localhost:3000

## API Documentation
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

## Production Deployment

### Backend Deployment
```bash
chmod +x deploy-backend.sh
./deploy-backend.sh
```

### Frontend Deployment
```bash
chmod +x deploy-frontend.sh
./deploy-frontend.sh
```

## Environment Variables
- `JWT_SECRET`: JWT secret key
- `DB_URL`: PostgreSQL connection URL
- `DB_USERNAME`: Database username
- `DB_PASSWORD`: Database password

## Security
- JWT-based authentication
- Role-based authorization
- Password encryption
- CORS configuration
- Input validation

## Database Schema
- Users (authentication, roles)
- Crops (crop management)
- Land (land plot management)
- Marketplace (listings)
- Transactions (order tracking)

## Testing
- Backend tests: `mvn test`
- Frontend tests: `npm test`
- Integration tests: `mvn verify`

## Contributing
1. Fork repository
2. Create feature branch
3. Commit changes
4. Push to branch
5. Create Pull Request

## License
MIT License
