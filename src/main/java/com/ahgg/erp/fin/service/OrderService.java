package com.ahgg.erp.fin.service;

import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.fin.dao.InvoiceDao;
import com.ahgg.erp.fin.dao.OrderDao;
import com.ahgg.erp.fin.dto.OrderDto;
import com.ahgg.erp.crm.model.Customer;
import com.ahgg.erp.fin.model.Invoice;
import com.ahgg.erp.fin.model.Order;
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
public class OrderService {

    @Autowired
    private OrderDao orderDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private InvoiceService invoiceService;

    public ResponseEntity<OrderDto> createOrder(OrderDto orderDto) {
        Order order = new Order();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(orderDto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            order.setCustomer(customer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found for id: " + orderDto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        BeanUtils.copyProperties(orderDto, order, "id", "customer");
        Order savedOrder = orderDao.save(order);
        System.out.println("Created Order: " + savedOrder);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(savedOrder));
    }

    public ResponseEntity<List<OrderDto>> readAllOrders() {
        List<OrderDto> orders = orderDao.findByDeletedAtIsNull()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        System.out.println("List of Orders: " + orders);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    public ResponseEntity<OrderDto> readOrder(Long id) {
        try {
            Order order = orderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(order));
        } catch (RuntimeException e) {
            System.out.println("Order not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<OrderDto> updateOrder(Long id, OrderDto orderDto) {
        try {
            Order existingOrder = orderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(orderDto, existingOrder, "id", "createdAt", "createdBy", "customer");
            Order updatedOrder = orderDao.save(existingOrder);
            System.out.println("Updated Order: " + updatedOrder);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedOrder));
        } catch (RuntimeException e) {
            System.out.println("Order not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<OrderDto> softDeleteOrder(Long id) {
        try {
            Order order = orderDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            order.setDeletedAt(LocalDateTime.now());
            orderDao.save(order);

            List<Invoice> invoices=invoiceService.getInvoicesByOrderId(id);
            invoices.forEach(invoice -> invoiceService.softDeleteInvoice(invoice.getId()));

            System.out.println("Soft-deleted Order with id: " + id);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(order));
        } catch (RuntimeException e) {
            System.out.println("Order not found with id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> countOrdersNotDeleted() {
        Long count = orderDao.countByDeletedAtIsNull();
        System.out.println("Count of Orders not deleted: " + count);
        return ResponseEntity.status(HttpStatus.OK).body(count);
    }

    private OrderDto convertToDto(Order order) {
        OrderDto dto = new OrderDto();
        BeanUtils.copyProperties(order, dto);
        dto.setCustomerId(order.getCustomer().getId());
        dto.setCustomerName(order.getCustomer().getName());
        return dto;
    }
    public Long getCountOfAllOrders() {
        return orderDao.countAllOrders();
    }

}
