#!/bin/bash

# Farmatta Backend Deployment Script
echo "Starting Farmatta Backend Deployment..."

# Build the application
echo "Building application..."
mvn clean package -DskipTests

# Create deployment directory
mkdir -p /opt/farmatta/backend

# Copy JAR file
cp target/farmatta-api-0.0.1-SNAPSHOT.jar /opt/farmatta/backend/

# Copy configuration
cp src/main/resources/application.yml /opt/farmatta/backend/

# Create systemd service
sudo tee /etc/systemd/system/farmatta-backend.service > /dev/null <<EOF
[Unit]
Description=Farmatta Backend Service
After=network.target

[Service]
Type=simple
User=root
WorkingDirectory=/opt/farmatta/backend
ExecStart=/usr/bin/java -jar farmatta-api-0.0.1-SNAPSHOT.jar
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
EOF

# Reload systemd and start service
sudo systemctl daemon-reload
sudo systemctl enable farmatta-backend
sudo systemctl start farmatta-backend

echo "Backend deployment completed!"
echo "Service status: sudo systemctl status farmatta-backend"
echo "Logs: sudo journalctl -u farmatta-backend -f"
