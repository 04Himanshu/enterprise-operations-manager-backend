package com.himanshu.EnterpriseOperationsManager.service.serviceImpl;

import com.himanshu.EnterpriseOperationsManager.dto.*;
import com.himanshu.EnterpriseOperationsManager.entity.Customer;
import com.himanshu.EnterpriseOperationsManager.entity.Inventory;
import com.himanshu.EnterpriseOperationsManager.entity.Order;
import com.himanshu.EnterpriseOperationsManager.entity.OrderItem;
import com.himanshu.EnterpriseOperationsManager.error.customException.ResourceNotFoundException;
import com.himanshu.EnterpriseOperationsManager.repository.CustomerRepository;
import com.himanshu.EnterpriseOperationsManager.repository.InventoryRepository;
import com.himanshu.EnterpriseOperationsManager.repository.OrderRepository;
import com.himanshu.EnterpriseOperationsManager.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;
    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional
    public OrderResponseDto createOrder(Order order) {
        Customer customer = order.getCustomer();
        if (customer == null) {
            throw new IllegalArgumentException("Customer information is required.");
        }

        Customer existingCustomer = customerRepository.findByUsername(customer.getUsername()).orElse(null);
        if (existingCustomer == null) {
            throw new IllegalArgumentException("Customer does not exist. Please register first.");
        }

        Order newOrder = Order.builder()
                .customer(existingCustomer)
                .orderDate(LocalDateTime.now())
                .paymentStatus(false)
                .status("Pending")
                .build();

        // Link OrderItems and update inventory
        List<OrderItem> orderItems = order.getOrderItems().stream().map(item -> {
            Inventory inventory = inventoryRepository.findById(item.getInventory().getId()).orElseThrow();

            if (inventory.getId() != null && inventory.getStockQuantity() < item.getQuantity()) {
                throw new IllegalArgumentException("Not enough stock for item: " + inventory.getName());
            }

            // Deduct stock
            inventory.setStockQuantity(inventory.getStockQuantity() - item.getQuantity());
            inventoryRepository.save(inventory);

            double totalAmount = inventory.getPrice() * item.getQuantity();

            // Build OrderItem
            return OrderItem.builder()
                    .order(newOrder)
                    .productName(inventory.getName())
                    .inventory(inventory)
                    .quantity(item.getQuantity())
                    .price(inventory.getPrice())
                    .totalPrice(totalAmount)
                    .build();
        }).collect(Collectors.toList());
        newOrder.setOrderItems(orderItems);
        Order savedOrder = orderRepository.save(newOrder);
        return modelMapper.map(savedOrder, OrderResponseDto.class);
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream()
                .map(order -> modelMapper.map(order, OrderResponseDto.class))
                .toList();
    }

    @Override
    public List<OrderResponseDto> getOrderByCustomerNameAndEmail(CustomerOrderRequestDto customerRequestDto) {
        List<Order> orderList = orderRepository.findOrdersByCustomerNameAndEmail(customerRequestDto);
        return orderList.stream()
                .map(order -> modelMapper.map(order, OrderResponseDto.class)).toList();
    }


    @Override
    public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setOrderDate(orderRequestDto.getOrderDate());
        order.setStatus(orderRequestDto.getStatus());
        order.setPaymentStatus(orderRequestDto.getPaymentStatus());
        return modelMapper.map(order, OrderResponseDto.class);
    }

    @Override
    public void cancelOrder(Long id) {
        Order order = orderRepository.findById(id).orElseThrow();
        orderRepository.delete(order);
    }

    //    This creates invoice for all orders to a single customer {this is cause error to manage}
    //    in future create invoice for last order of a customer
    @Override
    public List<InvoiceResponseDto> createInvoice(CustomerOrderRequestDto customerOrderRequestDto) {
        Customer customer = customerRepository.findByUsername(customerOrderRequestDto.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        List<Order> orders = customer.getOrders();

        return orders.stream().map(order -> {

            List<OrderItemDto> orderItemDto = order.getOrderItems().stream()
                    .map(item -> OrderItemDto.builder()
                            .productName(item.getProductName())
                            .quantity(item.getQuantity())
                            .price(item.getPrice())
                            .totalPrice(item.getTotalPrice())
                            .build())
                    .toList();

            double subTotal = addTotalItemsPrice(orderItemDto);

            return InvoiceResponseDto.builder()
                    .orderId(order.getId())
                    .date(order.getOrderDate())
                    .paymentStatus(order.getPaymentStatus())
                    .customerName(order.getCustomer().getName())
                    .username(order.getCustomer().getUsername())
                    .phone(order.getCustomer().getPhone())
                    .orderItems(orderItemDto)
                    .totalItemsPrice(subTotal)
                    .build();

        }).toList();
    }

    private double addTotalItemsPrice(List<OrderItemDto> orderItemDto) {
        double total = 0.0;
        for (OrderItemDto order : orderItemDto) {
            total += order.getTotalPrice();
        }
        return total;
    }

}
