package com.github.joaovks84.rest_with_spring_boot_and_java.service;

import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v1.ProductDTO;
import static com.github.joaovks84.rest_with_spring_boot_and_java.mapper.ObjectMapper.parseObject;
import static com.github.joaovks84.rest_with_spring_boot_and_java.mapper.ObjectMapper.parseListObject;
import com.github.joaovks84.rest_with_spring_boot_and_java.exception.ResourceNotFoundException;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Product;
import com.github.joaovks84.rest_with_spring_boot_and_java.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

@Service
public class ProductService {
    private final AtomicLong counter = new AtomicLong();
    private Logger logger = Logger.getLogger(ProductService.class.getName());
    @Autowired
    ProductRepository repository;
    public ProductDTO findProductById(Long id){
        logger.info("Finding product by id: " + id);
        var entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        return parseObject(entity, ProductDTO.class);
    }
    public ProductDTO createProduct(ProductDTO product){
        logger.info("Creating a new product: " + product);
        var entity = parseObject(product, Product.class);
        return parseObject(repository.save(entity), ProductDTO.class);
    }
    public ProductDTO updateProduct(ProductDTO product){
        logger.info("Updating product by id: " + product);
        Product entity = repository.findById(product.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Not records found for this id"));
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setCategory(product.getCategory());
        entity.setDescription(product.getDescription());
        entity.setImage(product.getImage());

        return parseObject(repository.save(entity), ProductDTO.class);
    }
    public void deleteProduct(Long id){
        logger.info("Deleting product by id: " + id);
        Product entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));
        repository.delete(entity);
    }
    public List<ProductDTO> findAllProducts(){
        logger.info("Finding all products");
        return parseListObject(repository.findAll(), ProductDTO.class);
    }
}
