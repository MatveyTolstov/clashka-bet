package com.example.demo.controller;

import com.example.demo.modeldto.CategoryMatchDTO;
import com.example.demo.service.CategoryMatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@Tag(name = "Категории матчей", description = "API для управления категориями")
@SecurityRequirement(name = "bearerAuth")
public class CategoryMatchController {
    private final CategoryMatchService categoryMatchService;

    @GetMapping
    @Operation(summary = "Получить все категории")
    public ResponseEntity<List<CategoryMatchDTO>> getAllCategories() {
        return ResponseEntity.ok(categoryMatchService.getAllCategories());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить категорию по ID")
    public ResponseEntity<CategoryMatchDTO> getCategoryById(@PathVariable Long id) {
        return categoryMatchService.getCategoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    @Operation(summary = "Создать категорию", description = "Только для администраторов и модераторов")
    public ResponseEntity<CategoryMatchDTO> createCategory(@Valid @RequestBody CategoryMatchDTO categoryDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryMatchService.createCategory(categoryDTO));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    @Operation(summary = "Обновить категорию", description = "Только для администраторов и модераторов")
    public ResponseEntity<CategoryMatchDTO> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryMatchDTO categoryDTO) {
        return ResponseEntity.ok(categoryMatchService.updateCategory(id, categoryDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Удалить категорию", description = "Только для администраторов")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryMatchService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}


