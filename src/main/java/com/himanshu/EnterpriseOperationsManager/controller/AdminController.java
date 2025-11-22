package com.himanshu.EnterpriseOperationsManager.controller;

import com.himanshu.EnterpriseOperationsManager.dto.*;
import com.himanshu.EnterpriseOperationsManager.entity.Customer;
import com.himanshu.EnterpriseOperationsManager.entity.Inventory;
import com.himanshu.EnterpriseOperationsManager.entity.User;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.AdminServiceImpl;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.CustomerServiceImpl;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.InventoryServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;


@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final CustomerServiceImpl customerService;
    private final InventoryServiceImpl inventoryService;
    private final AdminServiceImpl adminService;

    //Customer Apis
    @GetMapping("/getCustomerById/{id}")
    public ResponseEntity<CustomerResponseDto> getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping("/addCustomer")
    public ResponseEntity<CustomerResponseDto> addCustomer(@RequestBody CustomerRequestDto customerRequestDto) {
        CustomerResponseDto customerResponseDto = customerService.addCustomer(customerRequestDto);
        return new ResponseEntity<>(customerResponseDto, HttpStatus.OK);
    }

    @PutMapping("/updateCustomer/{id}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(@PathVariable Long id, @RequestBody CustomerRequestDto customerRequestDto) {
        return ResponseEntity.ok(customerService.updateCustomer(id, customerRequestDto));
    }

    @DeleteMapping("/deleteCustomer/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
    }

    @GetMapping("/allCustomers")
    public ResponseEntity<List<Customer>> allCustomers() {
        List<Customer> customers = customerService.allCustomers();
        if (!customers.isEmpty()) {
            return new ResponseEntity<>(customers, HttpStatus.OK);
        }
        return new ResponseEntity<>(Collections.emptyList(), HttpStatus.OK);
    }

    @PostMapping("/getCustomerByNameAndUsername")
    public ResponseEntity<Customer> getCustomerByNameAndUsername(@RequestBody CustomerOrderRequestDto customerCredential) {
        Customer customer = customerService.getCustomerByNameAndUsername(customerCredential.getName(), customerCredential.getUsername());
        return ResponseEntity.ok(customer);
    }


    //    Inventory Apis
    @GetMapping("/getAllInventory")
    public ResponseEntity<List<Inventory>> getAllInventory() {
        List<Inventory> inventory = inventoryService.getAllInventory();
        return ResponseEntity.ok(inventory);
    }

    @GetMapping("/getInventoryById/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {
        Inventory inventory = inventoryService.getInventoryById(id);
        return ResponseEntity.ok(inventory);
    }

    @PostMapping("/addInventory")
    public ResponseEntity<Inventory> addInventory(@RequestBody Inventory inventory) {
        Inventory savedInventory = inventoryService.addInventory(inventory);
        return ResponseEntity
                .status(HttpStatus.CREATED) // 201 CREATED
                .body(savedInventory);
    }

    @PutMapping("/updateInventory/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable Long id, @RequestBody Inventory inventoryDetails) {
        Inventory updated = inventoryService.updateInventory(id, inventoryDetails);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/updateStockQuantity/{id}")
    public int updateStockQuantity(@PathVariable Long id, @RequestBody int stockQuantity) {
        return inventoryService.updateStockQuantity(id, stockQuantity);
    }


    @DeleteMapping("/deleteInventory/{id}")
    public ResponseEntity<String> deleteInventory(@PathVariable Long id) {
        boolean deleted = inventoryService.deleteInventory(id);
        if (deleted) {
            return ResponseEntity.ok("Inventory deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Inventory not found");
        }
    }

    //    User Api
    @GetMapping("/users")
    public ResponseEntity<List<User>> getUsers() {
        List<User> users = adminService.getUsers();
        return ResponseEntity.ok(users);
    }

    //Authorities
    @GetMapping("/promoteUserToStaff")
    public ResponseEntity<UserResponseDto> promoteUserToStaff(@RequestBody UserRequestDto username) {
        return ResponseEntity.ok(adminService.promoteUserToStaff(username));
    }

}
