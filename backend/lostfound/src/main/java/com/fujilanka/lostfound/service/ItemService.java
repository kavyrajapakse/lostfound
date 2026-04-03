package com.fujilanka.lostfound.service;

import com.fujilanka.lostfound.entity.Item;
import com.fujilanka.lostfound.repository.ItemRepository;
import org.springframework.stereotype.Service;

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

    public List<Item> getAll() {
        return repo.findAll();
    }

    public List<Item> getByType(String type) {
        return repo.findByType(type);
    }
}