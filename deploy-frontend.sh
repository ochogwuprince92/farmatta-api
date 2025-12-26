#!/bin/bash

# Farmatta Frontend Deployment Script
echo "Starting Farmatta Frontend Deployment..."

# Navigate to frontend directory
cd farmatta-web

# Install dependencies
echo "Installing dependencies..."
npm install

# Build for production
echo "Building for production..."
npm run build

# Create deployment directory
sudo mkdir -p /var/www/farmatta

# Copy build files
sudo cp -r out/* /var/www/farmatta/

# Set permissions
sudo chown -R www-data:www-data /var/www/farmatta
sudo chmod -R 755 /var/www/farmatta

# Create Nginx configuration
sudo tee /etc/nginx/sites-available/farmatta > /dev/null <<EOF
server {
    listen 80;
    server_name your-domain.com;

    root /var/www/farmatta;
    index index.html;

    location / {
        try_files \$uri \$uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host \$host;
        proxy_set_header X-Real-IP \$remote_addr;
        proxy_set_header X-Forwarded-For \$proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto \$scheme;
    }
}
EOF

# Enable site
sudo ln -s /etc/nginx/sites-available/farmatta /etc/nginx/sites-enabled/
sudo nginx -t
sudo systemctl reload nginx

echo "Frontend deployment completed!"
echo "Nginx configuration created and reloaded"
