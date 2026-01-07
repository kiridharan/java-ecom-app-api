package com.ecom.shop_api.repository;

import com.ecom.shop_api.entity.Cart;
import com.ecom.shop_api.entity.CartItem;
import com.ecom.shop_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    Optional<CartItem> findByCartAndProduct(Cart cart, Product product);
}
