package com.smartcommerce.product.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String sku;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal price;


    @ManyToOne(fetch = FetchType.LAZY, optional=false)
    @JoinColumn(name="category_id", nullable = false)
    private Category category;

    @Column(nullable = false)
    private boolean active=true;

    @Column(name="created_at", nullable = false,
    insertable = true,updatable = false)
    private LocalDateTime createdAT;

    @Column(name="updated_at", nullable = false,
            insertable = true,updatable = false)
    private LocalDateTime updatedAT;


}
