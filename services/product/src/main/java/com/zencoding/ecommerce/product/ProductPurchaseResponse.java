package com.zencoding.ecommerce.product;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductPurchaseResponse {

    private Integer productId;
    private String name;
    private String description;
    private double quantity;
    private BigDecimal price;
}
