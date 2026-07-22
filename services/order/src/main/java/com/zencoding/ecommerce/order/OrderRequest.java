package com.zencoding.ecommerce.order;

import com.zencoding.ecommerce.product.PurchaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {

    private Integer id;

    private String reference;

    @Positive(message = "Quantity should be more than or equal to 0")
    private BigDecimal totalAmount;

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    @NotNull(message = "Customer ID is required")
    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @NotEmpty(message = "")
    private List<PurchaseRequest> products;
}
