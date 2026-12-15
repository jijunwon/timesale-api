# timesale-api

Linux(WSL) 환경에서 개발하는 Spring Boot 타임세일 쇼핑몰 API입니다.

## Stack

- Java 17
- Spring Boot 4
- Spring Web / Data JPA / Security / Validation
- PostgreSQL
- Maven Wrapper (`./mvnw`)

## Local infra

Postgres / Redis는 별도 Docker Compose로 띄웁니다.

```bash
cd ~/backend-lab
docker compose up -d
```

| Service  | Host            | Notes                          |
|----------|-----------------|--------------------------------|
| Postgres | `localhost:5432` | DB `appdb` / user `junwon`     |
| Redis    | `localhost:6379` | (아직 앱 의존성에 미연결)       |

## Run

```bash
./mvnw spring-boot:run
```

기본 포트: `8080`

## Project layout

```
src/main/java/com/junwon/timesale/   # application code
src/main/resources/                  # application.properties, static, templates
src/test/java/                       # tests
```
