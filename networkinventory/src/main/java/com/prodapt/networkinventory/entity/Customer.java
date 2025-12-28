package com.prodapt.networkinventory.entity;

import com.prodapt.networkinventory.entity.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer")
@Getter
@Setter
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String name;
    private String address;
    private String neighborhood;
    private String plan;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "splitter_id")
    private Splitter splitter;

    private Integer assignedPort;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<AssignedAsset> assignedAssets = new ArrayList<>();
}

