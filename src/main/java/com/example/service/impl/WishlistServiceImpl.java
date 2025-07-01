package com.example.service.impl;

import com.example.entity.WishlistItem;
import com.example.mapper.WishlistMapper;
import com.example.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WishlistServiceImpl implements WishlistService {
    WishlistMapper wishlistMapper;

    @Autowired
    public WishlistServiceImpl(WishlistMapper wishlistMapper) {
        this.wishlistMapper = wishlistMapper;
    }

    @Override
    public boolean add(int aid, int productId) {
        return wishlistMapper.insert(aid, productId) > 0;
    }

    @Override
    public boolean remove(int aid, int productId) {
        return wishlistMapper.delete(aid, productId) > 0;
    }

    @Override
    public List<WishlistItem> list(int aid) {
        return wishlistMapper.findByAid(aid);
    }
}
