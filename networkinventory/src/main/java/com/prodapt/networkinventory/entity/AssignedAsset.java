package com.prodapt.networkinventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "assigned_assets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignedAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private Asset asset;

    private LocalDateTime assignedOn;
}

