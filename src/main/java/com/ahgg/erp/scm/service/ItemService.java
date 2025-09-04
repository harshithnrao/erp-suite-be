package com.ahgg.erp.scm.service;

import com.ahgg.erp.scm.dao.CategoryDao;
import com.ahgg.erp.scm.dao.ItemDao;
import com.ahgg.erp.scm.dto.ItemDto;
import com.ahgg.erp.scm.model.*;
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
public class ItemService {

    @Autowired
    private ItemDao itemDao;

    @Autowired
    private CategoryDao categoryDao;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @Autowired
    private ServiceOrderService serviceOrderService;

    @Autowired
    private LogisticService logisticService;

    @Autowired
    private RateSheetService rateSheetService;

    public ResponseEntity<ItemDto> createItem(ItemDto itemDto) {
        Item item = new Item();
        try {
            Category category = categoryDao.findByCodeAndDeletedAtIsNull(itemDto.getCategoryCode())
                    .orElseThrow(RuntimeException::new);
            item.setCategoryCode(category);
        } catch (RuntimeException e) {
            System.out.println("Category not found or soft deleted: " + itemDto.getCategoryCode());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        if (itemDao.existsByCode(itemDto.getCode())) {
            System.out.println("Item code already exists: " + itemDto.getCode());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        BeanUtils.copyProperties(itemDto, item, "id", "categoryCode");
        itemDao.save(item);
        System.out.println("Created Item: " + item);
        ItemDto itemDto1 = convertToItemDTO(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(itemDto1);
    }


    public ResponseEntity<List<ItemDto>> readAllItems() {
        List<ItemDto> itemList1 = itemDao.findByDeletedAtIsNull().
                stream()
                .filter(item -> item.getDeletedAt() == null)
                .map(this::convertToItemDTO)
                .collect(Collectors.toList());
        System.out.println("ListOfItems: " + itemList1);
        return ResponseEntity.status(HttpStatus.OK).body(itemList1);
    }

    public ResponseEntity<ItemDto> readItem(Long id) {
        try {
            Item item = itemDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            ItemDto itemDto = convertToItemDTO(item);
            return ResponseEntity.status(HttpStatus.OK).body(itemDto);
        } catch (RuntimeException e) {
            System.out.println("Item not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ItemDto> updateItem(Long id, ItemDto itemDto) {
        try {
            Item existingItem = itemDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(itemDto, existingItem, "id", "createdAt", "createdBy");
            Item updatedItem = itemDao.save(existingItem);
            System.out.println("Updated Item: " + updatedItem);
            ItemDto itemDto1 = convertToItemDTO(updatedItem);
            return ResponseEntity.status(HttpStatus.OK).body(itemDto1);
        } catch (RuntimeException e) {
            System.out.println("Item not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    @Transactional
    public ResponseEntity<ItemDto> softDeleteItem(Long id) {
        try {
            Item item = itemDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            item.setDeletedAt(LocalDateTime.now());
            itemDao.save(item);
            ItemDto itemDto = convertToItemDTO(item);
            System.out.println("Deleted Item: " + itemDto);

            List<PurchaseOrder> purchaseOrders = purchaseOrderService.getPurchaseOrdersByItemCode(item.getCode());
            purchaseOrders.forEach(po -> purchaseOrderService.softDeletePurchaseOrder(po.getId()));

            List<ServiceOrder> serviceOrders = serviceOrderService.getServiceOrdersByItemCode(item.getCode());
            serviceOrders.forEach(so -> serviceOrderService.softDeleteServiceOrder(so.getId()));

            List<Logistic> logistics = logisticService.getLogisticsByItemCode(item.getCode());
            logistics.forEach(logistic -> logisticService.softDeleteLogistic(logistic.getId()));

            List<RateSheet> rateSheets=rateSheetService.getRateSheetByItemCode(item.getCode());
            rateSheets.forEach(rateSheet -> rateSheetService.softDeleteRateSheet(rateSheet.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(itemDto);
        } catch (RuntimeException e) {
            System.out.println("Item Not Found With Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ItemDto convertToItemDTO(Item item) {
        ItemDto dto = new ItemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setCode(item.getCode());
        dto.setDescription(item.getDescription());
        dto.setCategoryCode(item.getCategoryCode().getCode());
        dto.setCategoryName(item.getCategoryCode().getName());
        dto.setPrice(item.getPrice());
        dto.setValidFrom(item.getValidFrom());
        dto.setValidTill(item.getValidTill());
        dto.setCreatedAt(item.getCreatedAt());
        dto.setUpdatedAt(item.getUpdatedAt());
        dto.setCreatedBy(item.getCreatedBy());
        dto.setModifiedBy(item.getModifiedBy());
        dto.setDeletedAt(item.getDeletedAt());
        dto.setVersion(item.getVersion());
        return dto;
    }

    public List<Item> getItemsByCategory(String code) {
        return itemDao.findByCategoryCodeAndDeletedAtIsNull(code);
    }
    public Long getCountOfAllItems() {
        return itemDao.countAllItems();
    }

}

