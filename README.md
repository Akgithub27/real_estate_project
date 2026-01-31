# RealNest - Real Estate Listing Platform

## Project Overview

RealNest is a full-stack Real Estate Listing Platform that enables users to list, browse, manage, and approve property listings. The system supports role-based access with Admin and Customer roles, comprehensive property management, and advanced search functionality.

---

## Project Structure

```
Real Estate Project/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/realnest/
│   │   │   │   ├── RealNestApplication.java          # Main Spring Boot App
│   │   │   │   ├── controller/
│   │   │   │   │   ├── AuthController.java           # Auth APIs (login/register)
│   │   │   │   │   ├── PropertyController.java       # Property CRUD APIs
│   │   │   │   │   ├── AdminPropertyController.java  # Admin Property Approval APIs
│   │   │   │   │   └── AdminUserController.java      # Admin User Management APIs
│   │   │   │   ├── service/
│   │   │   │   │   ├── UserService.java              # User business logic
│   │   │   │   │   ├── PropertyService.java          # Property business logic
│   │   │   │   │   └── JwtTokenProvider.java         # JWT token generation & validation
│   │   │   │   ├── entity/
│   │   │   │   │   ├── User.java                     # User entity (MySQL)
│   │   │   │   │   └── Property.java                 # Property entity (MySQL)
│   │   │   │   ├── repository/
│   │   │   │   │   ├── UserRepository.java           # User JPA repository
│   │   │   │   │   └── PropertyRepository.java       # Property JPA repository with search
│   │   │   │   ├── dto/
│   │   │   │   │   ├── UserDTO.java
│   │   │   │   │   ├── PropertyDTO.java
│   │   │   │   │   ├── AuthRequest.java
│   │   │   │   │   └── AuthResponse.java
│   │   │   │   ├── exception/
│   │   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   │   └── GlobalExceptionHandler.java   # Centralized error handling
│   │   │   │   ├── config/
│   │   │   │   │   ├── CorsConfig.java               # CORS configuration
│   │   │   │   │   └── SecurityConfig.java           # Spring Security config
│   │   │   │   └── security/
│   │   │   │       └── JwtAuthFilter.java            # JWT authentication filter
│   │   │   └── resources/
│   │   │       └── application.properties            # Database & app config
│   │   └── test/
│   │       └── java/com/realnest/service/
│   │           ├── UserServiceTest.java              # User service unit tests
│   │           └── PropertyServiceTest.java          # Property service unit tests
│   ├── pom.xml                                       # Maven dependencies
│   └── Dockerfile                                    # Docker image for backend
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   │   ├── Navbar.jsx                            # Navigation bar component
│   │   │   └── ProtectedRoute.jsx                    # Route protection wrapper
│   │   ├── pages/
│   │   │   ├── Home.jsx                              # Home page with search
│   │   │   ├── Login.jsx                             # Login page
│   │   │   ├── Register.jsx                          # Registration page
│   │   │   ├── PropertyDetail.jsx                    # Property details page
│   │   │   ├── CreateProperty.jsx                    # Create property page
│   │   │   └── Dashboard.jsx                         # User/Admin dashboard
│   │   ├── context/
│   │   │   └── AuthContext.jsx                       # Global auth state management
│   │   ├── api/
│   │   │   └── api.js                                # Axios API client with interceptors
│   │   ├── App.jsx                                   # Main app component & routing
│   │   ├── main.jsx                                  # React entry point
│   │   └── index.css                                 # Global tailwind styles
│   ├── index.html                                    # HTML entry point
│   ├── package.json                                  # Node dependencies
│   ├── vite.config.js                                # Vite configuration
│   ├── tailwind.config.js                            # Tailwind CSS config
│   ├── postcss.config.js                             # PostCSS config
│   ├── Dockerfile                                    # Docker image for frontend
│   └── .gitignore
│
└── README.md                                         # This file
```

---

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.1.5 (Java 17)
- **Database**: MySQL (Railway)
- **Authentication**: JWT (JSON Web Tokens)
- **Security**: Spring Security with BCrypt password encoding
- **API Documentation**: OpenAPI/Swagger UI
- **Testing**: JUnit 5, Mockito
- **Build Tool**: Maven
- **ORM**: JPA/Hibernate

### Frontend
- **Framework**: React 18.2.0
- **Routing**: React Router DOM v6
- **HTTP Client**: Axios with interceptors
- **Form Handling**: Formik + Yup validation
- **Styling**: Tailwind CSS
- **Bundler**: Vite
- **Notifications**: React Toastify

### Deployment
- **Backend**: Docker + JAR file
- **Frontend**: Docker + Nginx/Serve
- **Database**: MySQL (Railway)

---

## Database Schema

### Users Table
```sql
CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(50) NOT NULL,
  phone_number VARCHAR(20),
  is_active BOOLEAN DEFAULT true,
  created_at BIGINT,
  updated_at BIGINT
);
```

### Properties Table
```sql
CREATE TABLE properties (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(255) NOT NULL,
  description LONGTEXT NOT NULL,
  price DOUBLE NOT NULL,
  type VARCHAR(50) NOT NULL,
  location VARCHAR(255) NOT NULL,
  image_url VARCHAR(500),
  owner_id BIGINT NOT NULL,
  is_approved BOOLEAN DEFAULT false,
  status VARCHAR(50) DEFAULT 'PENDING',
  property_type VARCHAR(100),
  bedrooms INT,
  bathrooms INT,
  area_sqft DOUBLE,
  amenities LONGTEXT,
  date_listed BIGINT,
  created_at BIGINT,
  updated_at BIGINT
);
```

---

## API Endpoints

### Authentication Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login user |
| GET | `/api/auth/me` | Get current user (Protected) |

### Property Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/properties` | Get all approved properties (Paginated) |
| GET | `/api/properties/{id}` | Get property details |
| GET | `/api/properties/search` | Search properties with filters |
| GET | `/api/properties/user/my-properties` | Get user's properties (Protected) |
| POST | `/api/properties` | Create new property (Protected) |
| PUT | `/api/properties/{id}` | Update property (Protected) |
| DELETE | `/api/properties/{id}` | Delete property (Protected) |

### Admin Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/admin/properties/pending` | Get pending properties (Admin Only) |
| PUT | `/api/admin/properties/{id}/approve` | Approve property (Admin Only) |
| PUT | `/api/admin/properties/{id}/reject` | Reject property (Admin Only) |
| GET | `/api/admin/users` | Get all users (Admin Only) |
| GET | `/api/admin/users/{id}` | Get user details (Admin Only) |
| PUT | `/api/admin/users/{id}` | Update user (Admin Only) |
| DELETE | `/api/admin/users/{id}` | Delete user (Admin Only) |
| PUT | `/api/admin/users/{id}/deactivate` | Deactivate user (Admin Only) |

---

## Key Features

### Customer Features
✅ User Registration & Login with role-based access
✅ Create, Read, Update, Delete property listings
✅ Upload property images (ready for Cloudinary integration)
✅ View dashboard with owned properties
✅ Search and filter properties by location, price, type
✅ View detailed property information
✅ Submit properties for admin approval

### Admin Features
✅ View all pending property listings
✅ Approve or reject property listings
✅ Manage user accounts (view, edit, delete, deactivate)
✅ View approved and rejected properties
✅ User management dashboard

### Security Features
✅ JWT-based authentication
✅ BCrypt password encryption
✅ Role-based access control (RBAC)
✅ CORS configuration
✅ Protected API endpoints
✅ Centralized exception handling
✅ Input validation with Hibernate Validator

---

## Data Flow

### User Registration & Login
1. User submits email, password, and role
2. Backend validates input and checks email uniqueness
3. Password is encrypted with BCrypt
4. JWT token is generated and returned
5. Token stored in localStorage for subsequent requests

### Property Creation Workflow
1. Authenticated user creates property with details
2. Property saved to database with status "PENDING"
3. Admin views pending properties in dashboard
4. Admin approves/rejects property
5. Property status updated to "APPROVED" or "REJECTED"
6. Only approved properties visible in search/home page

### Search & Filter
1. User enters search criteria (location, price range, type, keywords)
2. Frontend sends API request with filters
3. Backend executes dynamic JPA query with parameters
4. Results returned in paginated format
5. Only approved properties displayed

---

## Frontend Routes

| Route | Component | Protection |
|-------|-----------|-----------|
| `/` | Home | Public |
| `/login` | Login | Public |
| `/register` | Register | Public |
| `/property/:id` | PropertyDetail | Public |
| `/create-property` | CreateProperty | Protected (CUSTOMER) |
| `/dashboard` | Dashboard | Protected (Any) |

---

## Configuration Files

### Backend (application.properties)
- Database: Railway MySQL credentials
- JWT: Secret key and expiration (24 hours)
- CORS: Allowed origins for localhost:3000 and localhost:5173
- Server port: 8080
- Logging levels

### Frontend
- API Base URL: http://localhost:8080/api
- Dev Server: localhost:3000 with proxy to backend
- Build output: dist/ folder

---

## Testing

### Backend Tests
- **UserServiceTest**: Tests user registration, authentication, retrieval
- **PropertyServiceTest**: Tests property CRUD and approval workflows
- **Framework**: JUnit 5, Mockito for mocking

Run tests:
```bash
cd backend
mvn test
```

---

## Deployment Ready
✅ Backend: Dockerized Spring Boot application
✅ Frontend: Dockerized React application
✅ Database: Railway MySQL (cloud-hosted)
✅ Environment variables configured
✅ CORS properly configured
✅ API documentation via Swagger UI

---

## Future Enhancements
- Image upload to Cloudinary
- Email notifications
- Property reviews and ratings
- Advanced search filters
- Payment integration
- Real-time notifications
- Property comparison
- Saved favorites
- Agent management

---

## Notes
- Database credentials are configured in `application.properties`
- JWT secret key should be changed in production
- CORS origins should be updated for production domains
- Consider adding rate limiting for API endpoints
- Implement audit logging for admin actions

