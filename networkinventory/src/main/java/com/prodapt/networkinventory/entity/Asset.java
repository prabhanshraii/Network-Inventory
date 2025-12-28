package com.prodapt.networkinventory.entity;

import com.prodapt.networkinventory.entity.enums.AssetStatus;
import com.prodapt.networkinventory.entity.enums.AssetType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

    @Entity
    @Table(name = "assets")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public class Asset {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true, nullable = false)
        private String serialNumber;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private AssetType type;

        private String model;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private AssetStatus status;

        private String location;

        private LocalDateTime createdAt;
    }

