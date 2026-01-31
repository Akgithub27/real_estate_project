# RealNest - Quick Start Guide

## 🚀 Get Started in 5 Minutes

### Prerequisites
- Git
- Docker & Docker Compose (Recommended)
- OR Java 17 + Node.js 18+ (For manual setup)

---

## Option 1: Quick Deploy with Docker Compose ⭐ (Recommended)

### Step 1: Clone/Setup Project
```bash
cd "Real Estate Project"
```

### Step 2: Start Services
```bash
docker-compose up -d
```

### Step 3: Wait for Services to Start
```bash
# Check status
docker-compose logs -f
```

### Step 4: Access Applications
- **Frontend**: http://localhost:3000
- **Backend**: http://localhost:8080
- **API Docs**: http://localhost:8080/swagger-ui/index.html

### Step 5: Test Login
```
Email: admin@test.com
Password: admin123
Role: ADMIN (for admin features)
```

---

## Option 2: Manual Setup (Without Docker)

### Backend Setup
```bash
cd backend
mvn clean package -DskipTests
java -jar target/realnest-backend-1.0.0.jar
```

Backend runs on: http://localhost:8080

### Frontend Setup (New Terminal)
```bash
cd frontend
npm install
npm run dev
```

Frontend runs on: http://localhost:3000

---

## 🧪 Testing the Application

### 1. Register as New Customer
1. Open http://localhost:3000
2. Click "Register"
3. Fill in email, password, select "Customer"
4. Click Register

### 2. Create a Property
1. Login with your customer account
2. Click "Create New Property"
3. Fill in property details
4. Submit for approval

### 3. Admin Approval
1. Open new browser in incognito
2. Register as Admin user (select ADMIN role)
3. Go to Dashboard
4. See pending properties
5. Approve or Reject properties

### 4. View Approved Properties
1. Login as customer
2. Go to Home page
3. Search and filter properties
4. View property details

---

## 📚 API Testing

### Using cURL

#### Register User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email":"user@example.com",
    "password":"password123",
    "role":"CUSTOMER"
  }'
```

#### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email":"user@example.com",
    "password":"password123",
    "role":"CUSTOMER"
  }'
```

#### Get Properties
```bash
curl http://localhost:8080/api/properties?page=0&size=10
```

#### Create Property (with token)
```bash
curl -X POST http://localhost:8080/api/properties \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -d '{
    "title":"Beautiful House",
    "description":"A beautiful 3BHK house",
    "price":500000,
    "type":"SALE",
    "location":"New York",
    "propertyType":"House",
    "bedrooms":3,
    "bathrooms":2,
    "areaSqft":2000
  }'
```

### Using Swagger UI
Open: http://localhost:8080/swagger-ui/index.html
- All endpoints documented
- Try-out feature to test APIs
- No authentication needed for public endpoints

---

## 🔧 Common Issues & Solutions

### Port Already in Use
```bash
# Kill process on port
lsof -ti:8080 | xargs kill -9  # Backend
lsof -ti:3000 | xargs kill -9  # Frontend
```

### Database Connection Error
```bash
# Verify connection
mysql -h containers-us-west-165.railway.app \
  -P 7507 \
  -u root \
  -pRThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
```

### Docker Container Won't Start
```bash
# Check logs
docker-compose logs backend
docker-compose logs frontend

# Rebuild images
docker-compose down
docker-compose build --no-cache
docker-compose up -d
```

### CORS or API Errors
- Ensure backend is running on :8080
- Check browser console for errors
- Verify Authorization header includes "Bearer " prefix

---

## 📁 Project Structure Summary

```
Real Estate Project/
├── backend/              # Spring Boot REST API
├── frontend/             # React SPA
├── docker-compose.yml    # One-command deployment
├── README.md             # Full documentation
├── DEPLOYMENT.md         # Detailed deployment guide
└── .env.example          # Environment variables template
```

---

## 🎯 Key Features

✅ User Registration & Login  
✅ Property Listing Management  
✅ Advanced Search & Filtering  
✅ Admin Approval Workflow  
✅ Role-Based Access Control  
✅ JWT Authentication  
✅ Responsive UI with Tailwind CSS  
✅ Comprehensive API Documentation  

---

## 📞 Support & Documentation

- **Full Documentation**: See `README.md`
- **Deployment Guide**: See `DEPLOYMENT.md`
- **API Documentation**: http://localhost:8080/swagger-ui/index.html
- **Frontend Routes**: Home, Login, Register, Dashboard, Property Details

---

## ✨ Next Steps

1. ✅ Start application with Docker Compose
2. ✅ Test user registration and login
3. ✅ Create and manage properties
4. ✅ Test admin approval features
5. ✅ Deploy to production (see DEPLOYMENT.md)

---

## 🚀 Production Deployment

When ready for production, see `DEPLOYMENT.md` for:
- Railway deployment
- Vercel/Netlify frontend
- Environment variable configuration
- Security best practices
- Monitoring and logging

Enjoy using RealNest! 🏠

