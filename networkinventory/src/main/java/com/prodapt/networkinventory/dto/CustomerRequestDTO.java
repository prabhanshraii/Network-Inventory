package com.prodapt.networkinventory.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequestDTO {

    private String name;
    private String address;
    private String neighborhood;
    private String plan;

    private Long splitterId;
    private Integer assignedPort;

    private String ontSerial;
    private String routerSerial;
}
