package com.Narxoz.Lab2;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
@Service
public class ItemService {
    private final List<Item> items = new ArrayList<>();
    @PostConstruct
    void seed() {
        items.add(new Item(1L, "Mac Book Pro", "8 GB RAM 256 GB SSD Intel Core i7", 1199.99));
        items.add(new Item(2L, "Mac Book Pro", "16 GB RAM 500 GB SSD Apple M1", 1499.99));
        items.add(new Item(3L, "Mac Book Pro", "16 GB RAM 1 TB SSD Apple M1", 1799.99));
        items.add(new Item(4L, "ASUS Tuf Gaming", "16 GB RAM 500 GB SSD Intel Core i7", 1299.99));
        items.add(new Item(5L, "HP Laser Pro", "8 GB RAM 500 GB SSD Intel Core i5", 999.99));
        items.add(new Item(6L, "Lenovo Legion", "32 GB RAM 512 GB SSD Intel Core i7", 1399.99));
    }
    public List<Item> findAll() {
        return items;
    }
    public Optional<Item> findById(Long id) {
        return items.stream().filter(i -> i.getId().equals(id)).findFirst();
    }
}
