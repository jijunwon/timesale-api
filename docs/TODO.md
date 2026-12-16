# TODO

지금 당장 해야 할 것만 적는다. (전체 순서는 [ROADMAP.md](ROADMAP.md))

## 현재 단계: 1. 기반

- [ ] Postgres 컨테이너 실행 확인 (`~/backend-lab`, `docker compose up -d`)
- [ ] `application.properties` → `application.yml` 전환
- [ ] DB 연결 설정 (`localhost:5432`, DB `appdb`, user `junwon`)
- [ ] JPA 설정 (`ddl-auto`, `show-sql`)
- [ ] Security 최소 설정 (전부 `permitAll`)
- [ ] 패키지 구조 잡기 (`com.junwon.timesale` 하위)
- [ ] `./mvnw spring-boot:run` 으로 기동 확인
