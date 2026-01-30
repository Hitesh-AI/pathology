#!/bin/bash

echo "===================================="
echo " Starting Spring Boot Backend "
echo "===================================="

cd "$(dirname "$0")" || exit 1

echo "Building backend..."
mvn clean install -DskipTests

if [ $? -ne 0 ]; then
  echo "❌ Backend build failed"
  exit 1
fi

echo "Starting backend on port 8080..."
mvn spring-boot:run
