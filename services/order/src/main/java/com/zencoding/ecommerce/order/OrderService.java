package com.zencoding.ecommerce.order;

import com.zencoding.ecommerce.customer.CustomerClient;
import com.zencoding.ecommerce.customer.CustomerResponse;
import com.zencoding.ecommerce.exception.BusinessException;
import com.zencoding.ecommerce.kafka.OrderConfirmation;
import com.zencoding.ecommerce.kafka.OrderProducer;
import com.zencoding.ecommerce.orderline.OrderLineRequest;
import com.zencoding.ecommerce.orderline.OrderLineService;
import com.zencoding.ecommerce.product.PurchaseRequest;
import com.zencoding.ecommerce.product.ProductClient;
import com.zencoding.ecommerce.product.PurchaseResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;

    public Integer create(OrderRequest request) {
        CustomerResponse customer = this.customerClient.findById(request.getCustomerId())
                .orElseThrow(() -> new BusinessException("Cannot create Order. The customer is not exist."));

        List<PurchaseResponse> purchasedProducts = this.productClient.purchaseProduct(request.getProducts());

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

        /* Send order confirmation */
        OrderConfirmation orderConfirmation = OrderConfirmation.builder()
                .orderReference(request.getReference())
                .totalAmount(request.getTotalAmount())
                .paymentMethod(request.getPaymentMethod())
                .customer(customer)
                .products(purchasedProducts)
                .build();

        orderProducer.sendOrderConfirmation(orderConfirmation);

        return order.getId();
    }

    public List<OrderResponse> findAll() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .collect(Collectors.toList());
    }

    public OrderResponse findById(Integer id) {
        return orderRepository.findById(id)
                .map(orderMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
    }
}
