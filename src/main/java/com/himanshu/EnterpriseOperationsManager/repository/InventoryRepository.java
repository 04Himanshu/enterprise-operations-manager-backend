package com.himanshu.EnterpriseOperationsManager.repository;

import com.himanshu.EnterpriseOperationsManager.entity.Inventory;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    @Modifying
    @Transactional
    @Query(value = "UPDATE inventories SET stock_quantity = :stock_quantity WHERE id = :id", nativeQuery = true)
    int updateStockQuantity(@Param("id") Long id, @Param("stock_quantity") int stockQuantity);

    @Query(value = "SELECT * FROM inventory WHERE name = :name", nativeQuery = true)
    Inventory findByName(@Param("name") String name);
}