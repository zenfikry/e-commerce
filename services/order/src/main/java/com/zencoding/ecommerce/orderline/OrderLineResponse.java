package com.zencoding.ecommerce.orderline;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderLineResponse {

    private Integer id;
    private double quantity;
}
