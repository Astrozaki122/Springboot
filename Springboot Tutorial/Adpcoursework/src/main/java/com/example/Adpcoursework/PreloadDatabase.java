package com.example.Adpcoursework;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PreloadDatabase {
    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository){
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
                Product[] products = new Product[] {
                        new Product(0,"Portable SSD 1TB", 4.2, true, 23.3, false),
                        new Product(0,"Adjustable Laptop Stand", 1.56, false, 16.0, true),
                        new Product(0,"Wired Mouse", 0.78, true, 14.5, false)
                };
                for (Product product: products) {
                    productRepository.save(product);
                }
            }
        };
    }
}
