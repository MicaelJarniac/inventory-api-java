package com.example.inventory.repository;

import com.example.inventory.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemRepository {
    List<Item> findAll();
    Optional<Item> findById(String id);
    Item save(Item item);
    void deleteById(String id);
    boolean existsById(String id);
}
