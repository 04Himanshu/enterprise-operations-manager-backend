package com.himanshu.EnterpriseOperationsManager.service.serviceImpl;

import com.himanshu.EnterpriseOperationsManager.entity.Inventory;
import com.himanshu.EnterpriseOperationsManager.error.customException.ResourceNotFoundException;
import com.himanshu.EnterpriseOperationsManager.repository.InventoryRepository;
import com.himanshu.EnterpriseOperationsManager.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    public Inventory addInventory(Inventory inventory) {
//        inventoryRepository.findById(inventory.getName()).orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + inventory.getId()));
        Inventory inventories = Inventory.builder()
                .name(inventory.getName())
                .price(inventory.getPrice())
                .category(inventory.getCategory())
                .description(inventory.getDescription())
                .stockQuantity(inventory.getStockQuantity())
                .build();
        return inventoryRepository.save(inventories);
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @Override
    public Inventory getInventoryById(Long id) {
        return inventoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with this id: " + id));
    }

    @Override
    public Inventory updateInventory(Long id, Inventory inventory) {
        Inventory existedInventory = getInventoryById(id);
        if (existedInventory.getId() != null) {
            existedInventory.setName(inventory.getName());
            existedInventory.setPrice(inventory.getPrice());
            existedInventory.setCategory(inventory.getCategory());
            existedInventory.setDescription(inventory.getDescription());
            existedInventory.setStockQuantity(inventory.getStockQuantity());

            return inventoryRepository.save(existedInventory);
        }
        return null;
    }

    @Override
    public boolean deleteInventory(Long id) {
        Inventory existInventoryOrNot = getInventoryById(id);
        if (existInventoryOrNot.getId() != null) {
            inventoryRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public int updateStockQuantity(Long id, int stockQuantity) {
        Inventory existedInventory = getInventoryById(id);
        if (existedInventory.getId() != null) {
            return inventoryRepository.updateStockQuantity(id, stockQuantity);
        }
        return -1;
    }

}

