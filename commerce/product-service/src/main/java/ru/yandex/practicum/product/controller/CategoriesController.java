package ru.yandex.practicum.product.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.product.dto.CategoryDto;
import ru.yandex.practicum.product.dto.CreateCategoryRequest;
import ru.yandex.practicum.product.service.CategoriesService;

import java.util.List;

@RestController
@RequestMapping(path = "${controllers.categories.base-path}")
@RequiredArgsConstructor
@Validated
@SuppressWarnings("unused")
public class CategoriesController {
    private final CategoriesService categoriesService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryDto createCategory(@RequestBody @Valid CreateCategoryRequest request) {
        return categoriesService.createCategory(request);
    }

    @GetMapping
    public List<CategoryDto> getCategories() {
        return categoriesService.getCategories();
    }

    @GetMapping("/{id}")
    public CategoryDto getCategory(@PathVariable @Positive Long id) {
        return categoriesService.getCategory(id);
    }
}
