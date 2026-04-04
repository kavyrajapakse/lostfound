package com.fujilanka.lostfound.repository;

import com.fujilanka.lostfound.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;




public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByType(String type);

    List<Item> findByNameContainingIgnoreCase(String name);
}
