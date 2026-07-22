package com.zencoding.ecommerce.kafka;

import com.zencoding.ecommerce.customer.CustomerResponse;
import com.zencoding.ecommerce.order.PaymentMethod;
import com.zencoding.ecommerce.product.PurchaseResponse;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderConfirmation {

    private String orderReference;
    private BigDecimal totalAmount;
    private PaymentMethod paymentMethod;
    private CustomerResponse customer;
    private List<PurchaseResponse> products;
}
