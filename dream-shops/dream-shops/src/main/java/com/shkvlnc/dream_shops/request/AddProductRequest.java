package com.shkvlnc.dream_shops.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.shkvlnc.dream_shops.model.Category;
import lombok.Data;
//import jakarta.persistence.CascadeType;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;

@Data
public class AddProductRequest {
    private Long id;
    private String name;
    private String brand;
    private BigDecimal price;
    private int inventory;
    private String description;
    private Category category;
}
