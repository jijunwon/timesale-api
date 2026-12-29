# TODO

지금 당장 해야 할 것만 적는다. (전체 순서는 [ROADMAP.md](ROADMAP.md))

## 현재 단계: 4. 재고·동시성

- [ ] `TimeSale`에 재고(`stock`) 필드와 재고 차감 메서드 추가
- [ ] 요청/응답 DTO와 `TimeSaleService.create`에 `stock` 반영
- [ ] `TimeSaleService`에 구매(재고 1개 차감) 메서드 추가
- [ ] 재고 부족·진행 중이 아닌 세일 예외 처리 (409)
- [ ] `TimeSaleController`에 구매 API 추가
- [ ] 동시 요청 테스트로 재고가 어긋나는 문제 확인
- [ ] 락을 적용해 동시성 문제 해결
- [ ] 같은 테스트로 재고가 맞게 차감되는지 확인
