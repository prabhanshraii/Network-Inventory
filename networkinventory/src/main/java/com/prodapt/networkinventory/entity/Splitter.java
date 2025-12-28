package com.prodapt.networkinventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "splitter")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Splitter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long splitterId;

    private String model;
    private int portCapacity;
    private int usedPorts;

    @ManyToOne
    @JoinColumn(name = "fdh_id")
    private FDH fdh;
}
