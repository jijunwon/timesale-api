# Update

## 2026-12-15

- 프로젝트 방향 확정: 타임세일 쇼핑몰 API
- 스택 확정: WSL / Spring Boot(Java) / PostgreSQL / EC2는 추후
- `PROJECT.md` 추가
- 프로젝트명 `crew-api` → `timesale-api` 변경 (패키지·앱명 포함)
- `PROJECT.md`, `UPDATE.md`를 `docs/`로 이동
- 개발 로드맵 정리: 기반 → 상품 → 타임세일 → 재고 → 주문 → 인증 (로그인 후순위)

## 2026-12-16

- 1단계 기반 완료: `application.yml` 전환, Postgres 연결, JPA 설정, Security `permitAll`, 패키지 구조, 기동 확인
- 2단계 상품 CRUD 시작

## 2026-12-18

- 상품 도메인 일부: Product 엔티티 / Repository / 요청·응답 DTO

## 2026-12-19

- 상품 CRUD: ProductService / ProductController, 요청 DTO setter

## 2026-12-20

- 2단계 상품 CRUD 완료: 404 처리, curl로 등록·조회·수정·삭제 확인
- 3단계 타임세일 시작
- 타임세일 패키지 / TimeSale 엔티티 / Repository
- 타임세일 요청·응답 DTO 및 검증

## 2026-12-29

- 3단계 타임세일 완료: Service / Controller / 404 처리, curl로 등록·조회·진행 중 목록 확인
