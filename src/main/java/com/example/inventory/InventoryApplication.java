package com.example.inventory;

import com.example.inventory.model.Item;
import com.example.inventory.service.ItemService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class InventoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryApplication.class, args);
    }

    // Seed a couple of items at startup (optional, handy for demos)
    @Bean
    CommandLineRunner seed(ItemService service) {
        return args -> {
            service.create(new Item(null, "USB-C Cable", "1m braided cable", 25, new BigDecimal("19.90")));
            service.create(new Item(null, "Mechanical Keyboard", "75% layout, hot-swappable", 8, new BigDecimal("499.00")));
        };
    }
}
