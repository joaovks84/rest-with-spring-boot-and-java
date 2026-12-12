package com.github.joaovks84.rest_with_spring_boot_and_java.controllers;

import com.github.joaovks84.rest_with_spring_boot_and_java.service.ProductService;
import com.github.joaovks84.rest_with_spring_boot_and_java.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Product")
public class ProductController {
    @Autowired
    private ProductService service;
    @RequestMapping(value = "{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public Product findById(@PathVariable("id") String id){
        return service.findProductById(id);
    }
}
