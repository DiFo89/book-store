package com.example.bookstore.src.features.cartitem;

import com.example.bookstore.src.features.book.BookService;
import com.example.bookstore.src.features.cartitem.dto.ResponseCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.CreateCartItemDto;
import com.example.bookstore.src.features.cartitem.dto.UpdateCartItemDto;
import com.example.bookstore.src.features.cartitem.entity.CartItem;
import com.example.bookstore.src.features.cartitem.exceptions.CartItemNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartItemService {
    final CartItemRepository cartItemRepository;
    final CartItemMapper cartItemMapper;
    final BookService bookService;

    CartItemService(CartItemRepository cartItemRepository, CartItemMapper cartItemMapper, BookService bookService){
        this.cartItemRepository = cartItemRepository;
        this.cartItemMapper = cartItemMapper;
        this.bookService = bookService;
    }

    @Transactional
    public ResponseCartItemDto createCartItem(CreateCartItemDto createCartItemDto){
        CartItem cartItem = cartItemRepository.save(cartItemMapper.fromCreateDto(createCartItemDto, bookService.getBookEntityById(createCartItemDto.bookId())));
        return cartItemMapper.toResponseEntity(cartItem);
    }

    public void deleteCartItemById(long id){
        CartItem cartItem = getCartItemEntityById(id);
        cartItemRepository.delete(cartItem);
    }
    public ResponseCartItemDto updateCartItem(UpdateCartItemDto updateCartItemDto){
        getCartItemEntityById(updateCartItemDto.id());
        CartItem updatedCartItem = cartItemMapper.fromUpdateDto(updateCartItemDto, bookService.getBookEntityById(updateCartItemDto.bookId()) );
        final CartItem updateResult = cartItemRepository.save(updatedCartItem);
        return cartItemMapper.toResponseEntity(updateResult);
    }
    public ResponseCartItemDto getCartItemById(long id){
        CartItem cartItem = getCartItemEntityById(id);
        return cartItemMapper.toResponseEntity(cartItem);
    }
    public List<ResponseCartItemDto> getCartItems(){
        List<CartItem> cartItems = cartItemRepository.findAll();
        return cartItems.stream().map(cartItemMapper::toResponseEntity).toList();
    }

    public CartItem getCartItemEntityById(long id){
        return cartItemRepository.findById(id).orElseThrow(()->new CartItemNotFoundException(id));
    }

}
