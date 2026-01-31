# RealNest - Deployment Guide

## Prerequisites

Before deploying, ensure you have the following installed:
- Git
- Java 17 (JDK)
- Maven 3.8+
- Node.js 18+
- npm or yarn
- Docker & Docker Compose (optional)
- Railway account (for MySQL database)

---

## Part 1: Database Setup (Railway MySQL)

### Step 1: Create Railway Project
1. Go to [railway.app](https://railway.app)
2. Sign up or login to your account
3. Click "Create New Project"
4. Select "MySQL" from the marketplace
5. Railway will provision a MySQL database

### Step 2: Get Database Credentials
1. Navigate to your Railway project
2. Click on the MySQL service
3. Copy the connection string or individual credentials:
   - **Host**: containers-us-west-165.railway.app
   - **Port**: 7507
   - **Username**: root
   - **Password**: RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
   - **Database**: railway

### Step 3: Verify Database Connection
```bash
mysql -h containers-us-west-165.railway.app -P 7507 -u root -pRThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
```

The database is now ready. Tables will be created automatically by Hibernate on first application run.

---

## Part 2: Backend Deployment

### Option A: Local Development (Recommended for Testing)

#### Step 1: Clone and Navigate
```bash
cd "Real Estate Project/backend"
```

#### Step 2: Update application.properties
The database configuration is already set in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://root:RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ@containers-us-west-165.railway.app:7507/railway
spring.datasource.username=root
spring.datasource.password=RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
```

#### Step 3: Build the Application
```bash
mvn clean package -DskipTests
```

#### Step 4: Run Locally
```bash
java -jar target/realnest-backend-1.0.0.jar
```

Or using Maven:
```bash
mvn spring-boot:run
```

Backend will be available at: `http://localhost:8080`

#### Step 5: Access Swagger API Documentation
```
http://localhost:8080/swagger-ui/index.html
```

---

### Option B: Docker Deployment (Production Ready)

#### Step 1: Build Docker Image
```bash
cd "Real Estate Project/backend"
mvn clean package -DskipTests
docker build -t realnest-backend:1.0.0 .
```

#### Step 2: Run Docker Container
```bash
docker run -d \
  --name realnest-backend \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL="jdbc:mysql://root:RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ@containers-us-west-165.railway.app:7507/railway" \
  -e SPRING_DATASOURCE_USERNAME="root" \
  -e SPRING_DATASOURCE_PASSWORD="RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ" \
  realnest-backend:1.0.0
```

Check logs:
```bash
docker logs -f realnest-backend
```

---

### Option C: Production Deployment on Render/Railway

#### Step 1: Push to GitHub
```bash
git init
git add .
git commit -m "Initial commit"
git push origin main
```

#### Step 2: Deploy on Railway
1. Go to Railway.app
2. Click "New Project" → "Deploy from GitHub"
3. Select your repository
4. Connect your GitHub account
5. Railway will automatically detect `pom.xml`
6. Set environment variables in Railway dashboard:
   - `PORT=8080`
   - `SPRING_DATASOURCE_URL`
   - `SPRING_DATASOURCE_USERNAME`
   - `SPRING_DATASOURCE_PASSWORD`

7. Deploy and Railway will provide a public URL

---

## Part 3: Frontend Deployment

### Option A: Local Development (Recommended for Testing)

#### Step 1: Navigate to Frontend
```bash
cd "Real Estate Project/frontend"
```

#### Step 2: Install Dependencies
```bash
npm install
```

#### Step 3: Update API Configuration
The API base URL is already configured in `src/api/api.js`:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

#### Step 4: Run Development Server
```bash
npm run dev
```

Frontend will be available at: `http://localhost:3000`

#### Step 5: Build for Production
```bash
npm run build
```

Output will be in the `dist/` folder.

---

### Option B: Docker Deployment (Production Ready)

#### Step 1: Build Docker Image
```bash
cd "Real Estate Project/frontend"
docker build -t realnest-frontend:1.0.0 .
```

#### Step 2: Run Docker Container
```bash
docker run -d \
  --name realnest-frontend \
  -p 3000:3000 \
  realnest-frontend:1.0.0
```

---

### Option C: Deploy on Vercel/Netlify (Recommended)

#### Step 1: Push to GitHub
```bash
git add .
git commit -m "Frontend initial commit"
git push origin main
```

#### Step 2: Deploy on Vercel
1. Go to [vercel.com](https://vercel.com)
2. Click "New Project"
3. Import your GitHub repository
4. Set build command: `npm run build`
5. Set output directory: `dist`
6. Add environment variables:
   ```
   VITE_API_BASE_URL=https://your-backend-domain/api
   ```
7. Click Deploy

#### Step 3: Deploy on Netlify
1. Go to [netlify.com](https://netlify.com)
2. Click "New site from Git"
3. Connect GitHub
4. Set build command: `npm run build`
5. Set publish directory: `dist`
6. Deploy

---

## Part 4: Docker Compose (Full Stack Local Deployment)

### Create docker-compose.yml in project root:
```yaml
version: '3.8'

services:
  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://root:RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ@containers-us-west-165.railway.app:7507/railway
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
    depends_on:
      - frontend

  frontend:
    build:
      context: ./frontend
      dockerfile: Dockerfile
    ports:
      - "3000:3000"
    environment:
      VITE_API_BASE_URL: http://localhost:8080/api
    depends_on:
      - backend
```

### Deploy:
```bash
docker-compose up -d
```

---

## Part 5: Verification Steps

### Step 1: Verify Backend
```bash
# Check if backend is running
curl http://localhost:8080/swagger-ui/index.html

# Test login endpoint
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@test.com","password":"admin123","role":"ADMIN"}'
```

### Step 2: Verify Frontend
```bash
# Open browser
http://localhost:3000

# Test login
Email: admin@test.com
Password: admin123
Role: ADMIN
```

### Step 3: Verify Database
```bash
mysql -h containers-us-west-165.railway.app -P 7507 -u root -pRThGqqXlyffGXyqQVkHVKsKgdfMajQAZ

# Check tables
USE railway;
SHOW TABLES;
```

---

## Part 6: Create Admin Account

### Method 1: Direct Database Insert
```sql
INSERT INTO users (name, email, password, role, is_active, created_at, updated_at) 
VALUES (
  'Admin User',
  'admin@test.com',
  '$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KUczARj3Qr7M3VoZCi',
  'ADMIN',
  true,
  UNIX_TIMESTAMP() * 1000,
  UNIX_TIMESTAMP() * 1000
);
```

Note: Password `$2a$10$slYQmyNdGzin7olVN3p5Be7DlH.PKZbv5H8KUczARj3Qr7M3VoZCi` is BCrypt hash of "admin123"

### Method 2: Use API
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email":"admin@test.com",
    "password":"admin123",
    "role":"ADMIN"
  }'
```

---

## Part 7: Environment Variables Summary

### Backend (.env or application.properties)
```
SPRING_DATASOURCE_URL=jdbc:mysql://root:RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ@containers-us-west-165.railway.app:7507/railway
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=RThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
JWT_SECRET=MySecretKeyForRealNestJWTAuthenticationPlatformWithStrongEncryption2024
JWT_EXPIRATION=86400000
SERVER_PORT=8080
```

### Frontend (.env)
```
VITE_API_BASE_URL=http://localhost:8080/api
```

---

## Part 8: Production Deployment Checklist

- [ ] Database backup configured
- [ ] JWT secret key changed in production
- [ ] CORS origins updated to production domain
- [ ] Environment variables secured (use secrets management)
- [ ] SSL/HTTPS enabled
- [ ] Rate limiting configured
- [ ] Logging enabled
- [ ] Error monitoring setup (Sentry/NewRelic)
- [ ] API keys secured (Cloudinary, if used)
- [ ] Database credentials stored in secrets manager
- [ ] CI/CD pipeline configured
- [ ] Health check endpoints configured
- [ ] Load balancer configured (if needed)

---

## Part 9: Troubleshooting

### Backend Issues

**Port already in use:**
```bash
# Kill process on port 8080
lsof -ti:8080 | xargs kill -9
```

**Database connection failed:**
```bash
# Verify connection
mysql -h containers-us-west-165.railway.app -P 7507 -u root -pRThGqqXlyffGXyqQVkHVKsKgdfMajQAZ
```

**JWT token issues:**
- Clear localStorage in browser
- Ensure JWT_SECRET is consistent
- Check token expiration time

### Frontend Issues

**CORS errors:**
- Verify backend CORS configuration
- Check API base URL is correct
- Ensure backend is running

**API calls failing:**
```bash
# Check if backend is running
curl http://localhost:8080/swagger-ui/index.html
```

---

## Part 10: Deployment URLs

### Local Deployment
- **Frontend**: http://localhost:3000
- **Backend**: http://localhost:8080
- **API Docs**: http://localhost:8080/swagger-ui/index.html
- **Database**: containers-us-west-165.railway.app:7507

### Production URLs (to be configured)
- **Frontend**: https://your-domain.com (Vercel/Netlify)
- **Backend**: https://api.your-domain.com (Railway/Render)
- **Database**: Railway MySQL (auto-configured)

---

## Final Notes

1. **Backup Database**: Always backup your Railway MySQL before major updates
2. **Monitor Performance**: Use Railway's monitoring tools for backend health
3. **Update Dependencies**: Regularly update Spring Boot and React dependencies
4. **Security Updates**: Keep Java and Node.js versions updated
5. **Logs**: Monitor application logs for errors and warnings

For more help:
- Railway Docs: https://docs.railway.app
- Spring Boot Docs: https://spring.io/projects/spring-boot
- React Docs: https://react.dev
- Vite Docs: https://vitejs.dev

