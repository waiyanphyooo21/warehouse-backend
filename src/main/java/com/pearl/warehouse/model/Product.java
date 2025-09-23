package com.pearl.warehouse.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
public class Product {
    @Id
    //@GeneratedValue(strategy = GenerationType.AUTO)  // optional
    private Integer productId;  // Integer

    private String productName;
    private String code;

    @ManyToOne
    @JoinColumn(name = "category_id")
    @JsonBackReference
    private Category category;

    public Product() {}

    public Product(Integer productId, String productName, String code, Category category) {
        this.productId = productId;
        this.productName = productName;
        this.code = code;
        this.category = category;
    }
}
