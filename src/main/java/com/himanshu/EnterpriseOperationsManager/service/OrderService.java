package com.himanshu.EnterpriseOperationsManager.service;

import com.himanshu.EnterpriseOperationsManager.dto.*;
import com.himanshu.EnterpriseOperationsManager.entity.Order;

import java.util.List;

public interface OrderService {

    OrderResponseDto createOrder(Order order);

    List<OrderResponseDto> getAllOrders();

    List<OrderResponseDto> getOrderByCustomerNameAndEmail(CustomerOrderRequestDto customerRequestDto);

    OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequestDto);

    void cancelOrder(Long id);

    List<InvoiceResponseDto> createInvoice(CustomerOrderRequestDto customerOrderRequestDto);

    //    OrderResponseDto getOrderById(Long id);

    //    String getOrderStatus(Long id);

}
