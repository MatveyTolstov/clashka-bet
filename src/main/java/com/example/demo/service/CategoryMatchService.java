package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.mapper.CategoryMatchMapper;
import com.example.demo.model.CategoryMatch;
import com.example.demo.modeldto.CategoryMatchDTO;
import com.example.demo.repository.CategoryMatchRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryMatchService {
    private final CategoryMatchRepository categoryMatchRepository;
    private final CategoryMatchMapper categoryMatchMapper;

    public List<CategoryMatchDTO> getAllCategories() {
        return categoryMatchRepository.findAll().stream()
                .map(categoryMatchMapper::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<CategoryMatchDTO> getCategoryById(Long id) {
        return categoryMatchRepository.findById(id)
                .map(categoryMatchMapper::toDTO);
    }

    public Optional<CategoryMatchDTO> getCategoryByName(String categoryName) {
        return categoryMatchRepository.findByCategoryName(categoryName)
                .map(categoryMatchMapper::toDTO);
    }

    @Transactional
    public CategoryMatchDTO createCategory(CategoryMatchDTO categoryDTO) {
        CategoryMatch category = new CategoryMatch();
        category.setCategoryName(categoryDTO.getCategoryName());
        CategoryMatch savedCategory = categoryMatchRepository.save(category);
        return categoryMatchMapper.toDTO(savedCategory);
    }

    @Transactional
    public CategoryMatchDTO updateCategory(Long id, CategoryMatchDTO categoryDTO) {
        CategoryMatch category = categoryMatchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Категория не найдена"));
        if (categoryDTO.getCategoryName() != null) {
            category.setCategoryName(categoryDTO.getCategoryName());
        }
        CategoryMatch savedCategory = categoryMatchRepository.save(category);
        return categoryMatchMapper.toDTO(savedCategory);
    }

    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryMatchRepository.existsById(id)) {
            throw new RuntimeException("Категория не найдена");
        }
        categoryMatchRepository.deleteById(id);
    }
}

