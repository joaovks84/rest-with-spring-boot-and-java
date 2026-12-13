package com.github.joaovks84.rest_with_spring_boot_and_java.model;

import jakarta.persistence.*;

import java.io.Serializable;
@Entity
@Table(name = "product")
public class Product implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column (name = "name", nullable = false, length = 100)
    private String name;
    @Column (name = "description", nullable = false, length = 100)
    private String description;
    @Column (name = "category", nullable = false, length = 100)
    private String category;
    @Column (name = "price", nullable = false, length = 20)
    private double price;
    @Column (name = "image", nullable = false, length = 100)
    private String image;

    public Product(){}
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }

    public Product viewProduct(){
        System.out.println("Nome do Produto: " + getName());
        System.out.println("Descrição do Produto: " + getDescription());
        System.out.println("Categoria do Produto: " + getCategory());
        System.out.println("Imagem do Produto: " + getImage());
        return viewProduct();
    }
}
