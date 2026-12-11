# Transfers API

Spring Boot API for money transfers with Postgres, containerised with Docker.

## Where I focused and why

I focused mostly on DevOps - Docker and CI.

Honestly, my API was already working in IntelliJ, but only on my laptop. It needed my Postgres, my setup, my env vars. If someone else tried to run it, it would probably break.

So I spent most of my time making it easy to run for anyone:
- `docker compose up --build` starts both the API and Postgres together
- I moved passwords and DB settings into `.env` instead of hardcoding them
- I added `init.sql` so the DB starts with some data
- I added GitHub Actions so tests run on every push

I picked this over a fancy frontend because I wanted the backend to actually be reliable first. A nice UI doesn't help if the service won't even start. I can add a simple frontend next.

## How to start the service
1. Copy env file: `cp .env.example .env`
2. Start everything: `docker compose up --build`
3. API: http://localhost:8080/transfers
4. Stop: `Ctrl + C`, then `docker compose down`

## How to run the tests
```bash
mvn test