package com.junwon.timesale.product.service;

import com.junwon.timesale.product.domain.Product;
import com.junwon.timesale.product.dto.ProductCreateRequest;
import com.junwon.timesale.product.dto.ProductResponse;
import com.junwon.timesale.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse create(ProductCreateRequest request) {
        Product product = new Product(
            request.getName(),
            request.getPrice(),
            request.getDescription()
        );
        Product saved = productRepository.save(product);
        return ProductResponse.from(saved);
    }

    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
            .map(ProductResponse::from)
            .toList();
    }

    public ProductResponse get(Long id) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다. id=" + id));
        return ProductResponse.from(product);
    }
    
    @Transactional
    public ProductResponse update(Long id, ProductCreateRequest request) {
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("상품을 찾을 수 없습니다. id=" + id));
        product.update(request.getName(), request.getPrice(), request.getDescription());
        return ProductResponse.from(product);
    }

    @Transactional
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("상품을 찾을 수 없습니다. id=" + id);
        }
        productRepository.deleteById(id);
    }
}