package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.ItemCountDto;
import com.ahgg.erp.scm.dto.ItemDto;
import com.ahgg.erp.scm.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/items")
@CrossOrigin("*")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemDto> createItem(@RequestBody ItemDto itemDto) {
        return itemService.createItem(itemDto);
    }

    @GetMapping
    public ResponseEntity<List<ItemDto>> readAllItems() {
        return itemService.readAllItems();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemDto> readItem(@PathVariable Long id) {
        return itemService.readItem(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemDto> updateItem(@PathVariable Long id, @RequestBody ItemDto itemDto) {
        return itemService.updateItem(id, itemDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ItemDto> softDeleteItem(@PathVariable Long id) {
        return itemService.softDeleteItem(id);
    }

    @GetMapping("/count")
    public ResponseEntity<ItemCountDto> getAllItemsCount() {
        Long itemCount = itemService.getCountOfAllItems();
        ItemCountDto response = new ItemCountDto("Total items", itemCount);
        return ResponseEntity.ok(response);
    }

}

