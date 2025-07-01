package com.example.service;


import com.example.entity.WishlistItem;
import java.util.List;

public interface WishlistService {
    boolean add(int aid, int productId);

    boolean remove(int aid, int productId);

    List<WishlistItem> list(int aid);
}