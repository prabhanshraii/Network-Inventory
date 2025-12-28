package com.prodapt.networkinventory.ServiceImplement;

import com.prodapt.networkinventory.dto.CustomerRequestDTO;
import com.prodapt.networkinventory.dto.CustomerResponseDTO;
import com.prodapt.networkinventory.entity.Asset;
import com.prodapt.networkinventory.entity.AssignedAsset;
import com.prodapt.networkinventory.entity.Customer;
import com.prodapt.networkinventory.entity.Splitter;
import com.prodapt.networkinventory.entity.enums.AssetStatus;
import com.prodapt.networkinventory.entity.enums.Status;
import com.prodapt.networkinventory.exception.BusinessException;
import com.prodapt.networkinventory.repository.AssetRepository;
import com.prodapt.networkinventory.repository.CustomerRepository;
import com.prodapt.networkinventory.repository.SplitterRepository;
import com.prodapt.networkinventory.service.CustomerService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final SplitterRepository splitterRepository;
    private final AssetRepository assetRepository;

    public CustomerServiceImpl(
            CustomerRepository customerRepository,
            SplitterRepository splitterRepository,
            AssetRepository assetRepository) {

        this.customerRepository = customerRepository;
        this.splitterRepository = splitterRepository;
        this.assetRepository = assetRepository;
    }
    private void validateSplitterCapacity(Splitter splitter) {

        if (splitter.getUsedPorts() >= splitter.getPortCapacity()) {
            throw new BusinessException(
                    "Splitter is full. No free ports available."
            );
        }
    }

    private void validatePortAvailability(Splitter splitter, Integer port) {

        boolean portUsed = customerRepository
                .existsBySplitterAndAssignedPort(splitter, port);

        if (portUsed) {
            throw new BusinessException(
                    "Port " + port + " is already in use on this splitter"
            );
        }
    }
    private void assignAssetToCustomer(Customer customer, String serialNumber) {

        Asset asset = assetRepository.findBySerialNumber(serialNumber)
                .orElseThrow(() ->
                        new BusinessException("Asset not found: " + serialNumber)
                );

        if (asset.getStatus() != AssetStatus.AVAILABLE) {
            throw new BusinessException(
                    "Asset " + serialNumber + " is not available"
            );
        }

        asset.setStatus(AssetStatus.ASSIGNED);

        AssignedAsset assignedAsset = new AssignedAsset();
        assignedAsset.setCustomer(customer);
        assignedAsset.setAsset(asset);
        assignedAsset.setAssignedOn(LocalDateTime.now());

        customer.getAssignedAssets().add(assignedAsset);
    }

    private Splitter getValidSplitter(Long splitterId) {

        return splitterRepository.findById(splitterId)
                .orElseThrow(() ->
                        new BusinessException("Invalid splitter ID: " + splitterId)
                );
    }

    private Customer mapToEntity(CustomerRequestDTO dto, Splitter splitter) {

        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setAddress(dto.getAddress());
        customer.setNeighborhood(dto.getNeighborhood());
        customer.setPlan(dto.getPlan());
        customer.setStatus(Status.PENDING);
        customer.setSplitter(splitter);
        customer.setAssignedPort(dto.getAssignedPort());

        return customer;
    }

    private CustomerResponseDTO mapToResponse(Customer customer) {

        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setCustomerId(customer.getCustomerId());
        dto.setName(customer.getName());
        dto.setStatus(customer.getStatus().name());
        dto.setSplitterName(customer.getSplitter().getModel());
        dto.setPort(customer.getAssignedPort());

        return dto;
    }

    @Override
    public void deactivateCustomer(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new BusinessException("Customer not found with id: " + customerId)
                );

        customer.setStatus(Status.INACTIVE);

        // release assigned assets
        for (AssignedAsset aa : customer.getAssignedAssets()) {
            Asset asset = aa.getAsset();
            asset.setStatus(AssetStatus.AVAILABLE);
        }

        // free splitter port
        Splitter splitter = customer.getSplitter();
        splitter.setUsedPorts(splitter.getUsedPorts() - 1);
    }


    @Override
    public CustomerResponseDTO getCustomer(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new BusinessException("Customer not found with id: " + customerId)
                );

        return mapToResponse(customer);
    }


    @Override
    public CustomerResponseDTO onboardCustomer(CustomerRequestDTO dto) {

        Splitter splitter = getValidSplitter(dto.getSplitterId());

        validateSplitterCapacity(splitter);
        validatePortAvailability(splitter, dto.getAssignedPort());

        Customer customer = mapToEntity(dto, splitter);
        customerRepository.save(customer);

        assignAssetToCustomer(customer, dto.getOntSerial());
        assignAssetToCustomer(customer, dto.getRouterSerial());

        splitter.setUsedPorts(splitter.getUsedPorts() + 1);

        return mapToResponse(customer);
    }
}
