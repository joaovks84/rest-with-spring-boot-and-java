package com.github.joaovks84.rest_with_spring_boot_and_java.data.dto.v2;

public class ProductDTOV2 {
    private Long id;
    private String name;
    private String description;
    private String category;
    private Double price;
    private String image;
    public ProductDTOV2(){}

    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public String getCategory(){
        return category;
    }
    public Double getPrice(){
        return price;
    }
    public String getImage(){
        return image;
    }
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setPrice(Double price){
        this.price = price;
    }
    public void setImage(String image){
        this.image = image;
    }
}
