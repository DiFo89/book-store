package com.example.bookstore.src.features.cartitem;

import com.example.bookstore.src.features.book.entity.Book;
import com.example.bookstore.src.features.cartitem.dto.ResponseCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.CreateCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.UpdateCartItemDto;
import com.example.bookstore.src.features.cartitem.entity.CartItem;
import org.springframework.stereotype.Component;

@Component
public class CartItemMapper {
    public CartItem fromCreateDto(CreateCartItemDto createCartItemDto, Book book){
        CartItem cartItem = new CartItem();

        cartItem.setQuantity(createCartItemDto.quantity());
        cartItem.setBook(book);

        return cartItem;
    }
    public CartItem fromUpdateDto(UpdateCartItemDto updateCartItemDto, Book book){
        CartItem cartItem = new CartItem();

        cartItem.setQuantity(updateCartItemDto.quantity());
        cartItem.setBook(book);
        cartItem.setId(updateCartItemDto.id());

        return cartItem;
    }
    public ResponseCartItemDto toResponseEntity(CartItem book){
        return new ResponseCartItemDto(book.getId(), book.getBook(), book.getQuantity());
    }
}
