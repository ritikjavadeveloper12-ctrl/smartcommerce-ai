package com.smartcommerce.product.mapper;

import com.smartcommerce.product.dto.request.ProductRequest;
import com.smartcommerce.product.dto.response.ProductResponse;
import com.smartcommerce.product.entity.Category;
import com.smartcommerce.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper
{
    public Product toEntity(ProductRequest request, Category category)
    {
        Product product = new Product();
        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(category);
        product.setActive(true);
        return product;
    }

    public ProductResponse toResponse(Product product)
    {
        return ProductResponse.builder()
                .id(product.getId())
                .sku(product.getSku())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .categoryId(product.getCategory().getId())
                .categoryName(product.getCategory().getName())
                .active(product.isActive())
                .createdAt(product.getCreatedAT())
                .updatedAt(product.getUpdatedAT())
                .build();
    }
    public void updateEntity(
            Product product,
            ProductRequest request,
            Category category) {

        product.setSku(request.getSku());
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCategory(category);
    }
}
