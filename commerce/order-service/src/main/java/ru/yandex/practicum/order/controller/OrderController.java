package ru.yandex.practicum.order.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.order.dto.CreateOrderRequest;
import ru.yandex.practicum.order.dto.OrderDto;
import ru.yandex.practicum.order.service.OrderService;
import ru.yandex.practicum.order.service.OrderOrchestrationService;

import java.util.List;

@RestController
@Validated
@RequestMapping(path = "${controllers.order.base-path}")
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class OrderController {
    private final OrderService orderService;
    private final OrderOrchestrationService orderOrchestrationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderDto createOrder(@RequestBody @Valid CreateOrderRequest request) {
        return orderOrchestrationService.createOrder(request);
    }

    @GetMapping("/{id}")
    public OrderDto getOrderById(@PathVariable long id) {
        return orderService.getOrderById(id);
    }

    @GetMapping
    public List<OrderDto> getOrders() {
        return orderService.getOrders();
    }

    @GetMapping("${controllers.order.by-email}")
    public List<OrderDto> getOrdersByEmail(@RequestParam(value = "email") @Email String email) {
        return orderService.getOrdersByEmail(email);
    }
}
