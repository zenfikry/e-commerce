package com.zencoding.ecommerce.address;

import lombok.*;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Validated
public class Address {

    private String street;
    private Integer locationId;
    private String province;
    private String city;
    private String district;
    private String subDistrict;
    private String zipCode;
}
