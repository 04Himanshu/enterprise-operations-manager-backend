package com.himanshu.EnterpriseOperationsManager.controller;

import com.himanshu.EnterpriseOperationsManager.dto.*;
import com.himanshu.EnterpriseOperationsManager.entity.Order;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.InvoiceServiceImpl;
import com.himanshu.EnterpriseOperationsManager.service.serviceImpl.OrderServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/staff")
public class StaffController {

    private final OrderServiceImpl orderService;
    private final InvoiceServiceImpl invoiceService;

    @PostMapping("/createOrder")
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody Order order) {
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping("/getAllOrders")
    public ResponseEntity<List<OrderResponseDto>> getAllOrders() {
        List<OrderResponseDto> allOrders = orderService.getAllOrders();
        return ResponseEntity.ok(allOrders);
    }

    @GetMapping("/getAllOrdersOfACustomer")
    public ResponseEntity<List<OrderResponseDto>> getAllOrdersOfACustomer(@RequestBody CustomerOrderRequestDto customerRequestDto) {
        List<OrderResponseDto> orders = orderService.getOrderByCustomerNameAndEmail(customerRequestDto);
        return ResponseEntity.ok(orders);
    }

    @PutMapping("/updateOrderStatus/{id}")
    public ResponseEntity<OrderResponseDto> updateOrder(@PathVariable Long id, @RequestBody OrderRequestDto orderRequestDto) {
        OrderResponseDto order = orderService.updateOrder(id, orderRequestDto);
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/cancelOrder/{id}")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "Order Canceled";
    }

    //    create Invoice
    @PostMapping("/createInvoice")
    public ResponseEntity<List<InvoiceResponseDto>> createInvoice(@RequestBody CustomerOrderRequestDto customerOrderRequestDto) {
        List<InvoiceResponseDto> invoice = orderService.createInvoice(customerOrderRequestDto);
        return ResponseEntity.ok(invoice);
    }

    @PostMapping("/createPdf")
    public ResponseEntity<InputStreamResource> createPdf(@RequestBody CustomerOrderRequestDto orderRequestDto) {
        ByteArrayInputStream pdf = invoiceService.createInvoice(orderRequestDto);

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=invoice.pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentLength(pdf.available())
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(pdf));
    }

}
