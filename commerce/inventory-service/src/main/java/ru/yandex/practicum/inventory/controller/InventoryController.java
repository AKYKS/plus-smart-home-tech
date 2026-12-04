package ru.yandex.practicum.inventory.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.inventory.dto.InventoryDto;
import ru.yandex.practicum.inventory.dto.ReserveRequest;
import ru.yandex.practicum.inventory.dto.ReserveResponse;
import ru.yandex.practicum.inventory.dto.UpdateInventoryRequest;
import ru.yandex.practicum.inventory.service.InventoryService;

import java.util.List;

@RestController
@RequestMapping(path = "${controllers.inventory.base-path}")
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class InventoryController {
    private final InventoryService inventoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InventoryDto createInventory(@RequestBody @Valid UpdateInventoryRequest request) {
        return inventoryService.createInventory(request);
    }

    @PostMapping("${controllers.inventory.reserve}")
    public ReserveResponse reserveInventory(@RequestBody @Valid ReserveRequest request) {
        return inventoryService.reserveInventory(request);
    }

    @PostMapping("${controllers.inventory.release}")
    public ReserveResponse releaseInventory(@RequestBody @Valid ReserveRequest request) {
        return inventoryService.releaseInventory(request);
    }

    @PutMapping
    public InventoryDto updateInventory(@RequestBody @Valid UpdateInventoryRequest request) {
        return inventoryService.updateInventory(request);
    }

    @GetMapping
    public List<InventoryDto> getInventories() {
        return inventoryService.getInventories();
    }

    @GetMapping("/{productId}")
    public InventoryDto getInventoryByProductId(@PathVariable long productId) {
        return inventoryService.getInventoryByProductId(productId);
    }
}
