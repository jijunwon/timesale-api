# TODO

지금 당장 해야 할 것만 적는다. (전체 순서는 [ROADMAP.md](ROADMAP.md))

## 현재 단계: 2. 상품 CRUD

- [x] `Product` 엔티티 만들기 (`product/domain`) — id, name, price, description, createdAt
- [x] `ProductRepository` 만들기 (`product/repository`, `JpaRepository`)
- [x] 요청/응답 DTO 만들기 + `@Valid` 검증 (name 필수, price 0 이상)
- [x] `ProductService` 만들기 (등록 / 조회 / 목록 / 수정 / 삭제)
- [x] `ProductController` 만들기 (`POST`, `GET`, `GET /{id}`, `PUT /{id}`, `DELETE /{id}`)
- [ ] 없는 상품 조회 시 404 처리 (`common`에 예외 + 핸들러)
- [ ] `curl` 로 등록 → 조회 → 수정 → 삭제 동작 확인
