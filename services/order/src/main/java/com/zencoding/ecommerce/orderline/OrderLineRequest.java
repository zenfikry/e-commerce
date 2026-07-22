package com.zencoding.ecommerce.orderline;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderLineRequest {

    private Integer id;
    private Integer orderId;
    private Integer productId;
    private double quantity;
}
