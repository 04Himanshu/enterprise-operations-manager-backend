package com.himanshu.EnterpriseOperationsManager.service;

import com.himanshu.EnterpriseOperationsManager.dto.CustomerOrderRequestDto;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

@Service
public interface InvoiceService {
    ByteArrayInputStream createInvoice(CustomerOrderRequestDto customerOrderRequestDto);
}
