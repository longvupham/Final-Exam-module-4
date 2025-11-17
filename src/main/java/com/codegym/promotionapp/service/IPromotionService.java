package com.codegym.promotionapp.service;

import com.codegym.promotionapp.model.Promotion;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IPromotionService {

    List<Promotion> findAll();

    List<Promotion> search(String title,
                           BigDecimal discount,
                           LocalDate startDate,
                           LocalDate endDate);

    Promotion findById(Long id);

    void save(Promotion promotion);

    void delete(Long id);
}