package com.heritageloom.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String artisan;

    private String region;

    @Column(nullable = false)
    private Double price;

    private Double usd;

    private String weave;
    private String material;
    private String color;

    private Integer stock;

    private Double rating;

    private Integer reviews;

    private String badge;

    @Column(length = 500)
    private String img;

    private Boolean certified;

    @Column(length = 1000)
    private String story;
}
