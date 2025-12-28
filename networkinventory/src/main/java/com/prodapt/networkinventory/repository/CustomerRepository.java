package com.prodapt.networkinventory.repository;

import com.prodapt.networkinventory.entity.Customer;
import com.prodapt.networkinventory.entity.Splitter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsBySplitterAndAssignedPort(
            Splitter splitter,
            Integer assignedPort
    );
}

