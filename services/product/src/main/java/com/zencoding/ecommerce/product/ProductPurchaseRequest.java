package com.zencoding.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductPurchaseRequest {

    @NotNull(message = "Product is required")
    private Integer productId;

    @NotNull(message = "Quantity is required")
    private double quantity;
}
