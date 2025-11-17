package com.codegym.promotionapp.repository;

import com.codegym.promotionapp.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    @Query("SELECT p FROM Promotion p " +
            "WHERE (:title IS NULL OR LOWER(p.title) LIKE LOWER(CONCAT('%', :title, '%'))) " +
            "AND (:discount IS NULL OR p.discount >= :discount) " +
            "AND (:startDate IS NULL OR p.startDate >= :startDate) " +
            "AND (:endDate IS NULL OR p.endDate <= :endDate)")
    List<Promotion> search(@Param("title") String title,
                           @Param("discount") BigDecimal discount,
                           @Param("startDate") LocalDate startDate,
                           @Param("endDate") LocalDate endDate);
}