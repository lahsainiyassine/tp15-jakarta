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

## Capture d'écran d'exécution

Commande exécutée : `.\mvnw.cmd package`

![Capture d'exécution - tp15-jakarta](screenshots/execution.png)
