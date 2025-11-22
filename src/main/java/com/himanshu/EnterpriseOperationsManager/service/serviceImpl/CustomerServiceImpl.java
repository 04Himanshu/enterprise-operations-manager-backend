package com.himanshu.EnterpriseOperationsManager.service.serviceImpl;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.CustomerRequestDto;
import com.himanshu.EnterpriseOperationsManager.dto.CustomerResponseDto;
import com.himanshu.EnterpriseOperationsManager.entity.Customer;
import com.himanshu.EnterpriseOperationsManager.error.customException.DuplicateEntryException;
import com.himanshu.EnterpriseOperationsManager.error.customException.ResourceNotFoundException;
import com.himanshu.EnterpriseOperationsManager.repository.CustomerRepository;
import com.himanshu.EnterpriseOperationsManager.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<CustomerResponseDto> getAllCustomer() {
        return customerRepository.findAll()
                .stream()
                .map(customer -> modelMapper.map(customer, CustomerResponseDto.class))
                .toList();
    }

    @Override
    public Customer getCustomerByNameAndUsername(String name, String username) {
        return customerRepository.findByNameAndUsername(name, username);
    }

    @Override
    public CustomerResponseDto addCustomer(CustomerRequestDto customerRequestDto) {
        Customer customer = customerRepository.findByUsername(customerRequestDto.getUsername()).orElse(null);
        if (customer != null) throw new DuplicateEntryException("Customer Already Existed");
        Customer mappedCustomer = modelMapper.map(customerRequestDto, Customer.class);
        Customer savedCustomer = customerRepository.save(mappedCustomer);
        return modelMapper.map(savedCustomer, CustomerResponseDto.class);
    }

    @Override
    public CustomerResponseDto updateCustomer(Long id, CustomerRequestDto customer) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        Customer mappedCustomer = modelMapper.map(existingCustomer, Customer.class);
        mappedCustomer.setName(customer.getName());
        mappedCustomer.setUsername(customer.getUsername());
        mappedCustomer.setPhone(customer.getPhone());
        mappedCustomer.setAddress(customer.getAddress());
        return modelMapper.map(customerRepository.save(mappedCustomer), CustomerResponseDto.class);
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        customerRepository.deleteById(id);
    }

    @Override
    public ResponseEntity<CustomerResponseDto> getCustomerById(Long id) {
        CustomerResponseDto customerResponseDto = customerRepository.findById(id)
                .map(customer -> modelMapper.map(customer, CustomerResponseDto.class)).orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        return ResponseEntity.ok(customerResponseDto);
    }

    @Override
    public List<Customer> allCustomers() {
        return customerRepository.findAll();
    }
}
