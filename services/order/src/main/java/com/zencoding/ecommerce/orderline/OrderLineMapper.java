package com.zencoding.ecommerce.orderline;

import com.zencoding.ecommerce.order.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderLineMapper {

    public OrderLine toEntity(OrderLineRequest request) {
        return OrderLine.builder()
                .id(request.getId())
                .order(Order.builder().id(request.getOrderId()).build())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .build();
    }

    public OrderLineResponse toResponse(OrderLine orderLine) {
        return OrderLineResponse.builder()
                .id(orderLine.getId())
                .quantity(orderLine.getQuantity())
                .build();
    }
}
