package com.example.service.impl;

import com.example.entity.ProductRankDTO;
import com.example.mapper.RankMapper;
import com.example.service.RankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankServiceImpl implements RankService {
    @Autowired
    private RankMapper rankMapper;

    @Override
    public List<ProductRankDTO> topSold(int limit) {
        return rankMapper.topSold30d(limit);
    }
}
