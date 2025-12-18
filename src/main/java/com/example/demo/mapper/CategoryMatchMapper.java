package com.example.demo.mapper;

import org.springframework.stereotype.Component;

import com.example.demo.model.CategoryMatch;
import com.example.demo.modeldto.CategoryMatchDTO;

@Component
public class CategoryMatchMapper {
    public CategoryMatchDTO toDTO(CategoryMatch category) {
        if (category == null) {
            return null;
        }
        return new CategoryMatchDTO(category.getId(), category.getCategoryName());
    }

    public CategoryMatch toEntity(CategoryMatchDTO categoryDTO) {
        if (categoryDTO == null) {
            return null;
        }
        CategoryMatch category = new CategoryMatch();
        category.setId(categoryDTO.getId());
        category.setCategoryName(categoryDTO.getCategoryName());
        return category;
    }
}


