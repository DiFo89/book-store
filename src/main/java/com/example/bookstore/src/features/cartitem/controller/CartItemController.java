package com.example.bookstore.src.features.cartitem.controller;

import com.example.bookstore.src.features.cartitem.CartItemService;
import com.example.bookstore.src.features.cartitem.dto.ResponseCartItemDto;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/cart-items")
public class CartItemController {
    private final CartItemService cartItemService;

    public CartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseCartItemDto getCartItemById(@PathVariable long id){
        return cartItemService.getCartItemById(id);
    }

}
