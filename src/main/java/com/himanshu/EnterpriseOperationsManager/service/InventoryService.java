package com.himanshu.EnterpriseOperationsManager.service;

import com.himanshu.EnterpriseOperationsManager.entity.Inventory;

import java.util.List;

public interface InventoryService {

    Inventory addInventory(Inventory inventory);

    List<Inventory> getAllInventory();

    Inventory getInventoryById(Long id);

    Inventory updateInventory(Long id, Inventory inventory);

    boolean deleteInventory(Long id);

    int updateStockQuantity(Long id, int stockQuantity);

}
