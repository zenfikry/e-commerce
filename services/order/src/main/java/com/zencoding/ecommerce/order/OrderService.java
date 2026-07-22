package com.zencoding.ecommerce.order;

import com.zencoding.ecommerce.customer.CustomerClient;
import com.zencoding.ecommerce.customer.CustomerResponse;
import com.zencoding.ecommerce.exception.BusinessException;
import com.zencoding.ecommerce.orderline.OrderLineRequest;
import com.zencoding.ecommerce.orderline.OrderLineService;
import com.zencoding.ecommerce.product.PurchaseRequest;
import com.zencoding.ecommerce.product.ProductClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final OrderLineService orderLineService;

    public Integer create(OrderRequest request) {
        CustomerResponse customer = this.customerClient.findById(request.getCustomerId())
                .orElseThrow(() -> new BusinessException("Cannot create Order. The customer is not exist."));

        this.productClient.purchaseProduct(request.getProducts());

        Order order = this.orderRepository.save(orderMapper.toEntity(request));

        for (PurchaseRequest purchaseRequest : request.getProducts()) {
            orderLineService.save(OrderLineRequest.builder()
                            .id(null)
                            .orderId(order.getId())
                            .productId(purchaseRequest.getProductId())
                            .quantity(purchaseRequest.getQuantity())
                            .build()
            );
        }

        /* TODO payment process */

        /* TODO send order confirmation (notification) */

        return null;
    }
}
