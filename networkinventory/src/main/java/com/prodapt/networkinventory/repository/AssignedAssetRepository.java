package com.prodapt.networkinventory.repository;

import com.prodapt.networkinventory.entity.AssignedAsset;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignedAssetRepository
        extends JpaRepository<AssignedAsset, Long> {
}
