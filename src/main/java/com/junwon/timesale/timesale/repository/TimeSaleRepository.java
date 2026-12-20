package com.junwon.timesale.timesale.repository;

import com.junwon.timesale.timesale.domain.TimeSale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TimeSaleRepository extends JpaRepository<TimeSale, Long> {
}