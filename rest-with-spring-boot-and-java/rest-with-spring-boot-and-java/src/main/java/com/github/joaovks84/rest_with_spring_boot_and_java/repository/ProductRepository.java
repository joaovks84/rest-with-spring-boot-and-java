package com.github.joaovks84.rest_with_spring_boot_and_java.repository;

import com.github.joaovks84.rest_with_spring_boot_and_java.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Long id(Long id);

}
