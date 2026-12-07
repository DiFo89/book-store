package com.example.bookstore.src.features.cartitem;

import com.example.bookstore.src.features.cartitem.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}
