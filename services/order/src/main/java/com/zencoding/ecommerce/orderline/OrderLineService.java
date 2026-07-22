package com.zencoding.ecommerce.orderline;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderLineService {

    private final OrderLineRepository orderLineRepository;
    private final OrderLineMapper orderLineMapper;

    public Integer save(OrderLineRequest request) {
        OrderLine orderLine = orderLineMapper.toEntity(request);
        return orderLineRepository.save(orderLine).getId();
    }
}
