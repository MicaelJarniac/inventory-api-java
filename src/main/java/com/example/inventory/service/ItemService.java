package com.example.inventory.service;

import com.example.inventory.exception.NotFoundException;
import com.example.inventory.model.Item;
import com.example.inventory.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public List<Item> list() {
        return repo.findAll();
    }

    public Item get(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Item not found: " + id));
    }

    public Item create(Item item) {
        item.setId(UUID.randomUUID().toString());
        return repo.save(item);
    }

    public Item update(String id, Item update) {
        Item existing = get(id);

        existing.setName(update.getName());
        existing.setDescription(update.getDescription());
        existing.setQuantity(update.getQuantity());
        existing.setUnitPrice(update.getUnitPrice());

        return repo.save(existing);
    }

    public void delete(String id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Item not found: " + id);
        }
        repo.deleteById(id);
    }
}
