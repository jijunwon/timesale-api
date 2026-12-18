package com.junwon.timesale.product.repository;

import com.junwon.timesale.product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}