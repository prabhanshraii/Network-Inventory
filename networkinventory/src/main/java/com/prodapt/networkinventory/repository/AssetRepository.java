package com.prodapt.networkinventory.repository;

import com.prodapt.networkinventory.entity.Asset;
import com.prodapt.networkinventory.entity.enums.AssetStatus;
import com.prodapt.networkinventory.entity.enums.AssetType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AssetRepository
        extends JpaRepository<Asset, Long> {

    Optional<Asset> findBySerialNumber(String serialNumber);

    List<Asset> findByAssetTypeAndStatus(
            AssetType type, AssetStatus status
    );
}

