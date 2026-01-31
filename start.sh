#!/bin/bash

# RealNest - Start Script
# This script starts the entire application stack

echo "=========================================="
echo "RealNest - Real Estate Platform"
echo "=========================================="
echo ""

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    echo "❌ Docker is not installed. Please install Docker first."
    echo "   https://www.docker.com/products/docker-desktop"
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose is not installed. Please install it first."
    exit 1
fi

echo "✅ Docker is installed"
echo "✅ Docker Compose is installed"
echo ""

# Start the application
echo "🚀 Starting RealNest Application..."
echo ""

docker-compose up -d

# Wait for services to be healthy
echo ""
echo "⏳ Waiting for services to start..."
sleep 10

# Check if services are running
BACKEND_STATUS=$(docker inspect -f '{{.State.Running}}' realnest-backend 2>/dev/null)
FRONTEND_STATUS=$(docker inspect -f '{{.State.Running}}' realnest-frontend 2>/dev/null)

echo ""
echo "=========================================="
echo "Service Status:"
echo "=========================================="

if [ "$BACKEND_STATUS" = "true" ]; then
    echo "✅ Backend: Running (http://localhost:8080)"
else
    echo "❌ Backend: Not running"
fi

if [ "$FRONTEND_STATUS" = "true" ]; then
    echo "✅ Frontend: Running (http://localhost:3000)"
else
    echo "❌ Frontend: Not running"
fi

echo ""
echo "=========================================="
echo "Quick Links:"
echo "=========================================="
echo "🏠 Frontend:    http://localhost:3000"
echo "⚙️  Backend:     http://localhost:8080"
echo "📚 API Docs:    http://localhost:8080/swagger-ui/index.html"
echo ""
echo "=========================================="
echo "Test Credentials:"
echo "=========================================="
echo "📧 Email:       admin@test.com"
echo "🔑 Password:    admin123"
echo "👤 Role:        ADMIN (or CUSTOMER)"
echo ""
echo "=========================================="
echo ""
echo "📖 For more help, see:"
echo "   - QUICKSTART.md for quick start guide"
echo "   - DEPLOYMENT.md for deployment options"
echo "   - README.md for full documentation"
echo ""
echo "View logs with: docker-compose logs -f"
echo "Stop services with: docker-compose down"
echo ""
echo "✨ RealNest is ready! Open http://localhost:3000 in your browser."
echo ""
