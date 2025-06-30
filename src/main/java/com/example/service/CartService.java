package com.example.service;

import com.example.entity.CartItem;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CartService {
    /**
     * 添加商品到购物车
     */
    boolean addToCart(Integer accountId, Integer productId, Integer quantity);

    /**
     * 移除购物车中的某个商品
     */
    boolean removeFromCart(Integer accountId, Integer productId);

    /**
     * 更新购物车中某个商品的数量
     */
    boolean updateCartItem(Integer accountId, Integer productId, Integer newQuantity);

    /**
     * 获取某个用户的购物车所有商品
     */
    List<CartItem> getCartItems(Integer accountId);

    /**
     * 清空购物车
     */
    boolean clearCart(Integer accountId);
}
