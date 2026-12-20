# TODO

지금 당장 해야 할 것만 적는다. (전체 순서는 [ROADMAP.md](ROADMAP.md))

## 현재 단계: 3. 타임세일

- [ ] `timesale` 패키지 구조 잡기 (`domain`, `repository`, `dto`, `service`, `controller`)
- [ ] `TimeSale` 엔티티 만들기 — productId, salePrice, startAt, endAt
- [ ] `TimeSaleRepository` 만들기
- [ ] 요청/응답 DTO + 검증 (salePrice 0 이상, startAt < endAt)
- [ ] `TimeSaleService` 만들기 (등록 / 조회 / 목록 / 진행 중 목록)
- [ ] `TimeSaleController` 만들기
- [ ] 없는 상품·타임세일 404 처리
- [ ] `curl` 로 등록 → 조회 → 진행 중 목록 동작 확인
