package com.rushikesh.productapi.controller.dto.res;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ProductResponse {
    private Long id;
    private String productName;
    private LocalDateTime createdOn;
}
