package com.junwon.timesale.timesale.repository;

import com.junwon.timesale.timesale.domain.TimeSale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSaleRepository extends JpaRepository<TimeSale, Long> {

    List<TimeSale> findByStartAtLessThanEqualAndEndAtGreaterThan(LocalDateTime startAt, LocalDateTime endAt);
}