package com.example.mockapi.controller;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mockapi.dto.CreateOrderRequest;
import com.example.mockapi.dto.UpdateOrderStatus;
import com.example.mockapi.model.OrderStatus;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

        private final AtomicInteger counter = new AtomicInteger(1);

        @PostMapping
        public ResponseEntity<?> createOrder(
                        @Valid @RequestBody CreateOrderRequest request) {

                // Mock product existence rule
                if (request.getProductDetails().getProductId() != 555) {
                        return ResponseEntity
                                        .status(HttpStatus.NOT_FOUND)
                                        .body(Map.of("message", "Product not found"));
                }

                String orderId = String.format(
                                "MOCK-ORDER-%03d",
                                counter.getAndIncrement());

                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(Map.of(
                                                "orderId", orderId,
                                                "status", "CREATED",
                                                "quantity", request.getProductDetails().getQuantity()));
        }

        private static final Pattern ORDER_ID_PATTERN = Pattern.compile("^MOCK-ORDER-\\d{3}$");

        @GetMapping("/{orderId}")
        public ResponseEntity<?> getOrder(@PathVariable String orderId) {

                // 1️⃣ Validate orderId format
                if (!ORDER_ID_PATTERN.matcher(orderId).matches()) {
                        return ResponseEntity
                                        .badRequest()
                                        .body(Map.of("message", "Invalid orderId"));
                }

                // 2️⃣ Mock "order not found"
                if (!"MOCK-ORDER-001".equals(orderId)) {
                        return ResponseEntity
                                        .status(HttpStatus.NOT_FOUND)
                                        .body(Map.of("message", "Order not found"));
                }

                // 3️⃣ Mock success response
                return ResponseEntity.ok(
                                Map.of(
                                                "order", Map.of(
                                                                "id", "MOCK-ORDER-001",
                                                                "status", "CREATED"),
                                                "item", Map.of(
                                                                "productId", 555,
                                                                "quantity", 2),
                                                "shipping", Map.of(
                                                                "addressId", 3001)));
        }

        @PutMapping("/{orderId}")
        public ResponseEntity<?> updateOrder(
                        @PathVariable String orderId,
                        @RequestBody CreateOrderRequest updateRequest) {

                // Validate orderId format
                if (!orderId.matches("^MOCK-ORDER-\\d+$")) {
                        return ResponseEntity.badRequest()
                                        .body(Map.of("message", "Invalid orderId"));
                }

                // Mock "order not found"
                if (!"MOCK-ORDER-001".equals(orderId)) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                        .body(Map.of("message", "Order not found"));
                }

                // Validate fields
                if (updateRequest.getUserId() == null || updateRequest.getAddressId() == null
                                || updateRequest.getProductDetails() == null
                                || updateRequest.getProductDetails().getQuantity() <= 0) {
                        return ResponseEntity.badRequest()
                                        .body(Map.of("message", "Invalid order data"));
                }

                // Return updated mock order
                Map<String, Object> response = Map.of(
                                "orderId", orderId,
                                "status", "UPDATED",
                                "quantity", updateRequest.getProductDetails().getQuantity());

                return ResponseEntity.ok(response);
        }

        @PatchMapping("/status")
        public ResponseEntity<?> updateOrderStatus(@RequestBody UpdateOrderStatus request) {

                String orderId = request.getOrderId();
                OrderStatus status = request.getStatus();

                if (orderId == null || orderId.isBlank()) {
                        return ResponseEntity
                                        .status(HttpStatus.BAD_REQUEST)
                                        .body(Map.of("errors", Map.of("orderId", "orderId is required")));
                }

                if (!orderId.matches("^MOCK-ORDER-\\d+$")) {
                        return ResponseEntity
                                        .status(HttpStatus.BAD_REQUEST)
                                        .body(Map.of("message", "Invalid orderId"));
                }

                // Return updated mock order
                Map<String, Object> response = Map.of(
                                "orderId", orderId,
                                "status", status.toString());

                return ResponseEntity.ok(response);
        }
}
