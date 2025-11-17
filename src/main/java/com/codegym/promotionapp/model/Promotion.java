package com.codegym.promotionapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{promotion.title.notBlank}")
    @Size(max = 200, message = "{promotion.title.size}")
    private String title;

    @NotNull(message = "{promotion.startDate.notNull}")
    @FutureOrPresent(message = "{promotion.startDate.futureOrPresent}")
    private LocalDate startDate;

    @NotNull(message = "{promotion.endDate.notNull}")
    @Future(message = "{promotion.endDate.future}")
    private LocalDate endDate;

    @NotNull(message = "{promotion.discount.notNull}")
    @DecimalMin(value = "10000", inclusive = false,
            message = "{promotion.discount.min}")
    private BigDecimal discount;

    @NotBlank(message = "{promotion.detail.notBlank}")
    @Size(max = 1000, message = "{promotion.detail.size}")
    @Column(length = 1000)
    private String detail;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}