# TP 15 : Conteneurisation avec Docker (`tp15-jakarta`)

## Build & Run
```bash
./mvnw clean package
docker build -t ens/springdocker:1.0 .
docker compose up -d
docker compose logs -f
```
- Application : `http://localhost:8080` (`/api/products`)
- MySQL : `localhost:3306` (`demo_db`)


## Captures d'écran d'exécution

### 1. Application Spring Boot Jakarta EE (`GET /` & `/api/products`)
![Application Spring Boot Jakarta EE (`GET /` & `/api/products`)](screenshots/01-api-products-live.png)

### 2. Conteneurisation `Dockerfile` & `docker-compose.yml`
![Conteneurisation `Dockerfile` & `docker-compose.yml`](screenshots/02-dockerfile-et-compose.png)

### 3. Tests et packaging JAR (`mvnw package`)
![Tests et packaging JAR (`mvnw package`)](screenshots/03-tests-et-package.png)
