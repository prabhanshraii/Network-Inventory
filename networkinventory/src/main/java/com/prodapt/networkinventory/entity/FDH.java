package com.prodapt.networkinventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fdh")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FDH {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fdhId;

    private String name;
    private String location;
    private String region;
    private int maxPorts;

    @OneToMany(mappedBy = "fdh", cascade = CascadeType.ALL)
    private List<Splitter> splitters = new ArrayList<>();
}
