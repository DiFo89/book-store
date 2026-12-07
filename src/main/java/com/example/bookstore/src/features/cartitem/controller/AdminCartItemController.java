package com.example.bookstore.src.features.cartitem.controller;

import com.example.bookstore.src.features.cartitem.CartItemService;
import com.example.bookstore.src.features.cartitem.dto.ResponseCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.CreateCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.UpdateCartItemDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@PreAuthorize("hasRole('ADMIN')")
@RequestMapping("api/admin/cart-items")
public class AdminCartItemController {
    private final CartItemService cartItemService;

    public AdminCartItemController(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseCartItemDto createCartItem(@Valid @RequestBody CreateCartItemDto createCartItemDto){
        return cartItemService.createCartItem(createCartItemDto);
    }

    @DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCartItem(@PathVariable long id){
        cartItemService.deleteCartItemById(id);
    }

    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseCartItemDto updateCartItem(@Valid @RequestBody UpdateCartItemDto updateCartItemDto){
        return cartItemService.updateCartItem(updateCartItemDto);
    }

    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseCartItemDto getCartItemById(@PathVariable long id){
        return cartItemService.getCartItemById(id);
    }
    @GetMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<ResponseCartItemDto> getCartItems(){
        return cartItemService.getCartItems();
    }
}
