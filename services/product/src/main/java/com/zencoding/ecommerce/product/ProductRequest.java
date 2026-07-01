package com.zencoding.ecommerce.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequest {

    private Integer id;

    @NotNull(message = "Name is required")
    private String name;

    @NotNull(message = "Description is required")
    private String description;

    @Positive(message = "Quantity should be more than or equal to 0")
    private double quantity;

    @Positive(message = "Quantity should be more than or equal to 0")
    private BigDecimal price;

    @NotNull(message = "Category is required")
    private Integer categoryId;
}
