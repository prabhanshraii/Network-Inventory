package com.prodapt.networkinventory.service;

import com.prodapt.networkinventory.dto.CustomerRequestDTO;
import com.prodapt.networkinventory.dto.CustomerResponseDTO;

public interface CustomerService {

    CustomerResponseDTO onboardCustomer(CustomerRequestDTO dto);

    CustomerResponseDTO getCustomer(Long customerId);

    void deactivateCustomer(Long customerId);
}

