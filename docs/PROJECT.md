# timesale-api

타임세일(한정특가) 쇼핑몰 REST API — 백엔드 학습용.

## Stack

- OS: WSL (Ubuntu)
- Language: Java 17
- Framework: Spring Boot 4
- DB: PostgreSQL
- Cache: Redis (추후)
- Deploy: AWS EC2 (추후)

## Scope (planned)

- 상품 / 타임세일
- 장바구니 / 주문
- 재고·동시성
- 인증·권한

## Roadmap

로그인부터 만들지 않는다. 도메인(상품·타임세일·재고)을 먼저 잡고, 주문에 “내 것”이 필요할 때 인증을 넣는다.

1. **기반** — DB 연결, `application.yml`, 패키지 구조  
   (Security는 의존성만 있으니 당분간 전부 `permitAll` 최소 설정)
2. **상품 CRUD** — 가장 단순한 도메인
3. **타임세일** — 시작/종료 시간, 할인가
4. **재고·동시성** — 이 프로젝트의 학습 포인트
5. **장바구니 / 주문** — 세일 가격·재고와 연결
6. **인증·권한 (JWT)** — 주문·장바구니 소유자 구분
7. **Redis 캐시** — 추후
8. **AWS EC2 배포** — 추후
