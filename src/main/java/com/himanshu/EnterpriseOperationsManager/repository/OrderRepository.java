package com.himanshu.EnterpriseOperationsManager.repository;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import com.himanshu.EnterpriseOperationsManager.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o WHERE o.customer.name = :#{#customerRequestDto.name} AND o.customer.username = :#{#customerRequestDto.username}")
    List<Order> findOrdersByCustomerNameAndEmail(@Param("customerRequestDto") CustomerOrderRequestDto customerRequestDto);

}