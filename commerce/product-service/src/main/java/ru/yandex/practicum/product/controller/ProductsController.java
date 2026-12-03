package ru.yandex.practicum.product.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.product.dto.CreateProductRequest;
import ru.yandex.practicum.product.dto.ProductDto;
import ru.yandex.practicum.product.dto.UpdateProductRequest;
import ru.yandex.practicum.product.service.ProductsService;

import java.util.List;

@RestController
@RequestMapping(path = "${controllers.products.base-path}")
@RequiredArgsConstructor
@Validated
@SuppressWarnings("unused")
public class ProductsController {
    private final ProductsService productsService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDto createProduct(@RequestBody @Valid CreateProductRequest request) {
        return productsService.createProduct(request);
    }

    @PatchMapping("/{id}")
    public ProductDto updateProduct(
            @PathVariable @Positive Long id,
            @RequestBody @Valid UpdateProductRequest request
    ) {
        return productsService.updateProduct(id, request);
    }

    @GetMapping("/{id}")
    public ProductDto getProduct(@PathVariable @Positive Long id) {
        return productsService.getProduct(id);
    }

    @GetMapping
    public List<ProductDto> getProducts() {
        return productsService.getProducts();
    }

    @GetMapping("${controllers.products.search}")
    public List<ProductDto> searchProducts(@RequestParam @NotBlank String query) {
        return productsService.searchProducts(query);
    }

    @GetMapping("${controllers.products.category}")
    public List<ProductDto> getProductsByCategory(@PathVariable @Positive Long categoryId) {
        return productsService.getProductsByCategory(categoryId);
    }
}
