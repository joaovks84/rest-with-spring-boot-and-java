package com.github.joaovks84.rest_with_spring_boot_and_java.controllers;

import com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.ProductDTO;
import com.github.joaovks84.rest_with_spring_boot_and_java.service.ProductService;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Product")
public class ProductController {
    @Autowired
    private ProductService service;
    @RequestMapping(value = "{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ProductDTO findById(@PathVariable("id") Long id){
        return service.findProductById(id);
    }
    @RequestMapping(method = RequestMethod.POST, produces =  MediaType.APPLICATION_JSON_VALUE)
    public ProductDTO createProduct(@RequestBody ProductDTO product){
        return service.createProduct(product);
    }
    @RequestMapping(method = RequestMethod.PUT, produces = MediaType.APPLICATION_JSON_VALUE)
    public ProductDTO updateProduct(@RequestBody ProductDTO product){
        return service.updateProduct(product);
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public void deleteProduct(@PathVariable Long id){
        service.deleteProduct(id);
    }
    @RequestMapping(value = "/List", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public List<ProductDTO> findAllProducts(){
        return service.findAllProducts();
    }
}
