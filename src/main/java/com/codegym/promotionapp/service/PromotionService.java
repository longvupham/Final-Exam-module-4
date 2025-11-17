package com.codegym.promotionapp.service;

import com.codegym.promotionapp.model.Promotion;
import com.codegym.promotionapp.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class PromotionService implements IPromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    @Override
    public List<Promotion> findAll() {
        return promotionRepository.findAll();
    }

    @Override
    public List<Promotion> search(String title,
                                  BigDecimal discount,
                                  LocalDate startDate,
                                  LocalDate endDate) {

        boolean noTitle = (title == null || title.trim().isEmpty());
        boolean noDiscount = (discount == null || discount.signum() == 0);
        boolean noStart = (startDate == null);
        boolean noEnd = (endDate == null);

        if (noTitle && noDiscount && noStart && noEnd) {
            return findAll();
        }

        String trimmedTitle = noTitle ? null : title.trim();
        return promotionRepository.search(trimmedTitle, discount, startDate, endDate);
    }

    @Override
    public Promotion findById(Long id) {
        return promotionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khuyến mãi id = " + id));
    }

    @Override
    public void save(Promotion promotion) {
        promotionRepository.save(promotion);
    }

    @Override
    public void delete(Long id) {
        promotionRepository.deleteById(id);
    }
}