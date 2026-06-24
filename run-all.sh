#!/bin/bash
echo "Starting all SmartHire services..."
cd eureka-server && mvn spring-boot:run &
sleep 10
cd ../api-gateway && mvn spring-boot:run &
sleep 5
cd ../job-service && mvn spring-boot:run &
sleep 5
cd ../application-service && mvn spring-boot:run &
sleep 5
cd ../notification-service && mvn spring-boot:run &
echo "All services started!"
echo "Eureka Dashboard: http://localhost:8761"
