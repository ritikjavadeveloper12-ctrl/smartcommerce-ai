package com.smartcommerce.product.mapper;

import com.smartcommerce.product.dto.request.CategoryRequest;
import com.smartcommerce.product.dto.response.CategoryResponse;
import com.smartcommerce.product.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper
{
    public Category toEntity(CategoryRequest request)
    {
        Category category = new Category();
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        return category;
    }

    public CategoryResponse toResponse(Category category)
    {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }
    public void  updateEntity(CategoryRequest request, Category category)
    {
        category.setName(request.getName());
        category.setDescription(request.getDescription());
    }
}
