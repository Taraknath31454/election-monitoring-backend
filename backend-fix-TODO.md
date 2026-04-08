# Backend Connection Fix - TODO Steps

## Approved Plan Steps (2024):
1. [x] Update application.properties: Change DB schema to 'election'
2. [x] Delete empty duplicate src/main/java/com/example/demo/config/SecurityConfig.java
3. [x] Update AuthController.java: @CrossOrigin(origins = \"*\")
4. [x] Rebuild: cd election-backend-main && mvn clean compile
5. [x] Restart server: mvn spring-boot:run  
6. [ ] Test connection from frontend (signup/login)
7. [ ] Verify no 'Backend not reachable' error

Backend target: localhost:8085
Frontend: localhost:5177 (current)

