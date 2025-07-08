package com.example.service;

import com.example.entity.ProductRankDTO;

import java.util.List;

public interface RankService {

    List<ProductRankDTO> topSold(int limit);
}
