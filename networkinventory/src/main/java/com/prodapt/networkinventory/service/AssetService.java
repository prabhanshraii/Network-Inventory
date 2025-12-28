package com.prodapt.networkinventory.service;

public interface AssetService {

    void assignAssetToCustomer(Long customerId, String serial);

    void releaseAssets(Long customerId);
}
