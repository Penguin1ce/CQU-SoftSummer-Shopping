package com.example.service.impl;

import com.example.entity.CartItem;
import com.example.mapper.CartMapper;
import com.example.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartServiceImpl implements CartService {

    CartMapper cartMapper;

    @Autowired
    public CartServiceImpl(CartMapper cartMapper) {
        this.cartMapper = cartMapper;
    }

    @Override
    public boolean addToCart(Integer accountId, Integer productId, Integer quantity) {
        return cartMapper.addToCart(accountId, productId, quantity);
    }

    @Override
    public boolean removeFromCart(Integer accountId, Integer productId) {
        return cartMapper.removeFromCart(accountId, productId);
    }

    @Override
    public boolean updateCartItem(Integer accountId, Integer productId, Integer newQuantity) {
        return cartMapper.updateCartItem(accountId, productId, newQuantity);
    }

    @Override
    public List<CartItem> getCartItems(Integer accountId) {
        return cartMapper.getCartItems(accountId);
    }

    @Override
    public boolean clearCart(Integer accountId) {
        return cartMapper.clearCart(accountId);
    }
}
