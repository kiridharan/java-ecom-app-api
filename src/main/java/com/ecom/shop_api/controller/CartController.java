package com.ecom.shop_api.controller;

import com.ecom.shop_api.dto.AddToCartRequest;
import com.ecom.shop_api.dto.ApiResponse;
import com.ecom.shop_api.dto.CartDTO;
import com.ecom.shop_api.service.CartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Tag(name = "Shopping Cart", description = "APIs for managing shopping cart")
public class CartController {

    private final CartService cartService;

    @GetMapping
    @Operation(summary = "Get cart", description = "Get or create a shopping cart for the session")
    public ResponseEntity<ApiResponse<CartDTO>> getCart(
            @Parameter(description = "Session ID") @RequestHeader(value = "X-Session-Id", required = false) String sessionId) {
        CartDTO cart = cartService.getOrCreateCart(sessionId);
        return ResponseEntity.ok(ApiResponse.success("Cart retrieved successfully", cart));
    }

    @PostMapping("/items")
    @Operation(summary = "Add to cart", description = "Add a product to the shopping cart")
    public ResponseEntity<ApiResponse<CartDTO>> addToCart(
            @Parameter(description = "Session ID") @RequestHeader(value = "X-Session-Id") String sessionId,
            @Valid @RequestBody AddToCartRequest request) {
        CartDTO cart = cartService.addToCart(sessionId, request);
        return ResponseEntity.ok(ApiResponse.success("Item added to cart successfully", cart));
    }

    @PutMapping("/items/{cartItemId}")
    @Operation(summary = "Update cart item", description = "Update the quantity of a cart item")
    public ResponseEntity<ApiResponse<CartDTO>> updateCartItem(
            @Parameter(description = "Session ID") @RequestHeader(value = "X-Session-Id") String sessionId,
            @Parameter(description = "Cart item ID") @PathVariable Long cartItemId,
            @Parameter(description = "New quantity") @RequestParam Integer quantity) {
        CartDTO cart = cartService.updateCartItem(sessionId, cartItemId, quantity);
        return ResponseEntity.ok(ApiResponse.success("Cart item updated successfully", cart));
    }

    @DeleteMapping("/items/{cartItemId}")
    @Operation(summary = "Remove from cart", description = "Remove an item from the shopping cart")
    public ResponseEntity<ApiResponse<CartDTO>> removeFromCart(
            @Parameter(description = "Session ID") @RequestHeader(value = "X-Session-Id") String sessionId,
            @Parameter(description = "Cart item ID") @PathVariable Long cartItemId) {
        CartDTO cart = cartService.removeFromCart(sessionId, cartItemId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart successfully", cart));
    }

    @DeleteMapping
    @Operation(summary = "Clear cart", description = "Remove all items from the shopping cart")
    public ResponseEntity<ApiResponse<Void>> clearCart(
            @Parameter(description = "Session ID") @RequestHeader(value = "X-Session-Id") String sessionId) {
        cartService.clearCart(sessionId);
        return ResponseEntity.ok(ApiResponse.success("Cart cleared successfully", null));
    }
}
