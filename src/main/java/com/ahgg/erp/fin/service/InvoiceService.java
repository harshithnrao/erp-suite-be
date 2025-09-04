package com.ahgg.erp.fin.service;

import com.ahgg.erp.fin.dao.OrderDao;
import com.ahgg.erp.fin.model.Order;
import com.ahgg.erp.fin.dao.InvoiceDao;
import com.ahgg.erp.fin.dto.InvoiceDto;
import com.ahgg.erp.fin.model.Invoice;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class InvoiceService {

    @Autowired
    private InvoiceDao invoiceDao;

    @Autowired
    private OrderDao orderDao;

    public ResponseEntity<InvoiceDto> createInvoice(InvoiceDto dto) {
        Invoice invoice = new Invoice();
        try {
            Order order = orderDao.findByIdAndDeletedAtIsNull(dto.getOrderId()).orElseThrow(RuntimeException::new);
            invoice.setOrder(order);
        } catch (RuntimeException e) {
            System.out.println("Order not found for id: " + dto.getOrderId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, invoice, "id", "order");
        Invoice savedInvoice = invoiceDao.save(invoice);
        System.out.println("Created Invoice: " + savedInvoice);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(savedInvoice));
    }

    public ResponseEntity<InvoiceDto> readInvoice(Long id) {
        try {
            Invoice invoice = invoiceDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            InvoiceDto dto = convertToDto(invoice);
            System.out.println("Invoice :" + dto);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("Invoice not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<InvoiceDto> updateInvoice(Long id, InvoiceDto dto) {
        try {
            Invoice invoice = invoiceDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, invoice, "id", "createdAt", "createdBy", "order");
            Invoice updatedInvoice = invoiceDao.save(invoice);
            System.out.println("Updated Invoice : " + updatedInvoice);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedInvoice));
        } catch (RuntimeException e) {
            System.out.println("Invoice not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<InvoiceDto> softDeleteInvoice(Long id) {
        try {
            Invoice invoice = invoiceDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            invoice.setDeletedAt(LocalDateTime.now());
            Invoice deletedInvoice = invoiceDao.save(invoice);
            System.out.println("Soft Deleted Invoice : " + deletedInvoice);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(invoice));
        } catch (RuntimeException e) {
            System.out.println("Order not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> count() {
        Long count = invoiceDao.countByDeletedAtIsNull();
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    private InvoiceDto convertToDto(Invoice invoice) {
        InvoiceDto dto = new InvoiceDto();
        BeanUtils.copyProperties(invoice, dto);
        dto.setOrderName(invoice.getOrder().getItem());
        dto.setOrderId(invoice.getOrder().getId());
        return dto;
    }


    public List<Invoice> getInvoicesByOrderId(Long id) {
        return invoiceDao.findByOrderIdAndDeletedAtIsNull(id);
    }

    public ResponseEntity<List<InvoiceDto>> readAllOrders() {
        List<InvoiceDto> dtos = invoiceDao.findByDeletedAtIsNull().stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("Invoices : " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public Double getTotalTaxAmount() {
        return invoiceDao.calculateTotalTaxAmount();
    }

}

