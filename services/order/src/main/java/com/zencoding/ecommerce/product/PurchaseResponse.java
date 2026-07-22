package com.zencoding.ecommerce.product;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseResponse {

    private Integer productId;
    private String productName;
    private String description;
    private BigDecimal price;
    private double quantity;
}
