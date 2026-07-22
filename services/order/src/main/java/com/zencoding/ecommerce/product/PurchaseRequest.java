package com.zencoding.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PurchaseRequest {

    @NotNull(message = "Product is required")
    private Integer productId;

    @Positive(message = "Quantity should be more than or equal to 0")
    private double quantity;

}
