package com.zencoding.ecommerce.customer;

import com.zencoding.ecommerce.address.Address;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerResponse {

    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private Address address;
}
