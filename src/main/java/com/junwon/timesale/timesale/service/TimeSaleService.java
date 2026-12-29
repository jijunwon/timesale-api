package com.junwon.timesale.timesale.service;

import com.junwon.timesale.common.ProductNotFoundException;
import com.junwon.timesale.product.repository.ProductRepository;
import com.junwon.timesale.timesale.domain.TimeSale;
import com.junwon.timesale.timesale.dto.TimeSaleCreateRequest;
import com.junwon.timesale.timesale.dto.TimeSaleResponse;
import com.junwon.timesale.timesale.repository.TimeSaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.junwon.timesale.common.TimeSaleNotFoundException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class TimeSaleService {

    private final TimeSaleRepository timeSaleRepository;
    private final ProductRepository productRepository;

    public TimeSaleService(TimeSaleRepository timeSaleRepository, ProductRepository productRepository) {
        this.timeSaleRepository = timeSaleRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public TimeSaleResponse create(TimeSaleCreateRequest request) {
        if (!productRepository.existsById(request.getProductId())) {
            throw new ProductNotFoundException(request.getProductId());
        }
        TimeSale timeSale = new TimeSale(
            request. getProductId(),
            request.getSalePrice(),
            request.getStartAt(),
            request.getEndAt()
        );
        TimeSale saved = timeSaleRepository.save(timeSale);
        return TimeSaleResponse.from(saved);
    }

    public TimeSaleResponse get(Long id) {
        TimeSale timeSale = timeSaleRepository.findById(id)
                    .orElseThrow(() -> new TimeSaleNotFoundException(id));
        return TimeSaleResponse.from(timeSale);
    }

    public List<TimeSaleResponse> getAll() {
        return timeSaleRepository.findAll().stream()
                .map(TimeSaleResponse::from)
                .toList();
    }

    public List<TimeSaleResponse> getActive() {
        LocalDateTime now = LocalDateTime.now();
        return timeSaleRepository.findByStartAtLessThanEqualAndEndAtGreaterThan(now, now).stream()
                .map(TimeSaleResponse::from)
                .toList();
    }
}