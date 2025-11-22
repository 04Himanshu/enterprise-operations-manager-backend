package com.himanshu.EnterpriseOperationsManager.repository;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.CustomerResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByUsername(String username);

    @Query(value = "SELECT * FROM customers c WHERE c.name = :name AND c.username = :username", nativeQuery = true)
    Customer findByNameAndUsername(@Param("name") String name, @Param("username") String username);

}