package com.ecommerce.Backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter

@Table(name = "products")
@ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long productId;
    @NotBlank
    @Size(min=5, message = "Product name must contain atLeast 5 characters")
    private String productName;
    @NotBlank
    @Size(min=10, message = "Product description must contain atLeast 10 characters")
    private String description;
    private String image;
    private Integer quantity;
    private double price;
    private double discount;
    private double SpecialPrice;


    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "seller_id")
    private User user;
}
