package com.github.joaovks84.rest_with_spring_boot_and_java.service;

import com.github.joaovks84.rest_with_spring_boot_and_java.model.Product;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class ProductService {
    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(ProductService.class.getName());

    public Product findProductById(String id){
        logger.info("Finding product by id: " + id);

        Product product = new Product();
        product.setId(counter.incrementAndGet());
        product.setName("Play Station 5");
        product.setCategory("Console");
        product.setDescription("Console Play Station 5, 512 GB mais 2 jogos");
        product.setPrice(4800);
        return product;
    }
}
