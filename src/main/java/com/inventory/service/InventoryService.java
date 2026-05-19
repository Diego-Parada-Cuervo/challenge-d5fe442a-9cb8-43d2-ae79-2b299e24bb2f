package com.inventory.service;

import com.inventory.model.InventoryItem;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryService {
    private final Map<Long, InventoryItem> inventory = new HashMap<>();
    private long nextId = 1;

    public InventoryItem addItem(InventoryItem item) {
        item.setId(nextId++);
        inventory.put(item.getId(), item);
        return item;
    }

    public InventoryItem getItem(Long id) {
        return inventory.get(id);
    }

    public void deleteItem(Long id) {
        inventory.remove(id);
    }
}