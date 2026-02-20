package com.rushikesh.productapi.service;

import com.rushikesh.productapi.controller.dto.req.ProductRequest;
import com.rushikesh.productapi.controller.dto.res.ProductResponse;
import com.rushikesh.productapi.entity.Item;
import com.rushikesh.productapi.entity.Product;
import com.rushikesh.productapi.repository.ItemRepository;
import com.rushikesh.productapi.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepo;
    private final ItemRepository itemRepo;

    public Page<ProductResponse> getAll(Pageable pageable) {
        return productRepo.findAll(pageable)
                .map(this::mapToResponse);
    }

    public ProductResponse getById(Long id) {
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToResponse(product);
    }

    @Transactional
    public ProductResponse create(ProductRequest request, String username) {

        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setCreatedBy(username);
        product.setCreatedOn(LocalDateTime.now());

        return mapToResponse(productRepo.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request, String username) {

        Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
        product.setProductName(request.getProductName());
        product.setModifiedBy(username);
        product.setModifiedOn(LocalDateTime.now());

        return mapToResponse(productRepo.save(product));
    }

    @Transactional
    public void delete(Long id) {
        productRepo.deleteById(id);
    }

    public List<Item> getItems(Long productId) {
        return itemRepo.findByProductId(productId);
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .productName(product.getProductName())
                .createdOn(product.getCreatedOn())
                .build();
    }
}
