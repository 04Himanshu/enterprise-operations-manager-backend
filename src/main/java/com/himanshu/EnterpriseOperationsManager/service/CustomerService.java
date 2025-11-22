package com.himanshu.EnterpriseOperationsManager.service;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.CustomerRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.CustomerResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.Customer;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface CustomerService {


    List<CustomerResponseDto> getAllCustomer();

   Customer getCustomerByNameAndUsername(String name, String username);

    CustomerResponseDto addCustomer(CustomerRequestDto customerRequestDto);

    CustomerResponseDto updateCustomer(Long id, CustomerRequestDto customer);

    void deleteCustomer(Long id);

    ResponseEntity<CustomerResponseDto> getCustomerById(Long id);

    List<Customer> allCustomers();
}
