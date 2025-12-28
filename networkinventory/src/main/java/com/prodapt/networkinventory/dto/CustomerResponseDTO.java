package com.prodapt.networkinventory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerResponseDTO {

    private Long customerId;
    private String name;
    private String status;
    private String splitterName;
    private Integer port;
}

