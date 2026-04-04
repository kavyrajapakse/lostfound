package com.fujilanka.lostfound.service;

import com.fujilanka.lostfound.entity.Item;
import com.fujilanka.lostfound.exception.ResourceNotFoundException;
import com.fujilanka.lostfound.repository.ItemRepository;
import org.springframework.stereotype.Service;
import com.fujilanka.lostfound.dto.ItemDTO;
import java.util.stream.Collectors;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repo;

    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Item save(Item item) {
        return repo.save(item);
    }

    public List<ItemDTO> getAll() {
        return repo.findAll().stream()
                .map(item -> new ItemDTO(
                        item.getId(),
                        item.getName(),
                        item.getType(),
                        item.getLocation(),
                        item.isReturned()
                ))
                .collect(Collectors.toList());
    }

    public List<Item> getByType(String type) {
        return repo.findByType(type);
    }

    public Item markAsReturned(Long id) {
        Item item = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setReturned(true);
        return repo.save(item);
    }

    public List<Item> searchByName(String name) {
        return repo.findByNameContainingIgnoreCase(name);
    }

    public void deleteItem(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Item not found");
        }
        repo.deleteById(id);
    }
}