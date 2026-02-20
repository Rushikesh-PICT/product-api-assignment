package com.rushikesh.productapi.service;

import com.rushikesh.productapi.controller.dto.req.ProductRequest;
import com.rushikesh.productapi.controller.dto.res.ProductResponse;
import com.rushikesh.productapi.repository.ItemRepository;
import com.rushikesh.productapi.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    ProductRepository productRepo;

    @Mock
    ItemRepository itemRepo;

    @InjectMocks
    ProductService service;

    @Test
    void shouldCreateProduct() {

        ProductRequest request = new ProductRequest();
        request.setProductName("Test Product");

        when(productRepo.save(any()))
                .thenAnswer(i -> i.getArgument(0));

        ProductResponse response = service.create(request, "admin");

        assertEquals("Test Product", response.getProductName());
    }
}