#!/bin/bash

kill -9 $(lsof -ti :8081)

mvn clean
sleep 1
mvn compile
sleep 1
mvn spring-boot:run