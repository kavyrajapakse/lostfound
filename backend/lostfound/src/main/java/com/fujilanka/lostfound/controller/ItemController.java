package com.fujilanka.lostfound.controller;

import com.fujilanka.lostfound.entity.Item;
import com.fujilanka.lostfound.service.ItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public Item createItem(@RequestBody Item item) {
        return service.save(item);
    }

    @GetMapping
    public List<Item> getAllItems() {
        return service.getAll();
    }

    @GetMapping("/type/{type}")
    public List<Item> getItemsByType(@PathVariable String type) {
        return service.getByType(type);
    }
}