package com.codegym.promotionapp.controller;

import com.codegym.promotionapp.model.Promotion;
import com.codegym.promotionapp.service.IPromotionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Controller
@RequestMapping("/promotion")
public class PromotionController {

    @Autowired
    private IPromotionService promotionService;

    // thể hiện danh sách và tìm kiếm
    @GetMapping
    public String list(@RequestParam(value = "title", required = false) String title,
                       @RequestParam(value = "discount", required = false) String discountStr,
                       @RequestParam(value = "startDate", required = false) String startStr,
                       @RequestParam(value = "endDate", required = false) String endStr,
                       @ModelAttribute("message") String message,
                       Model model) {

        BigDecimal discount = null;
        LocalDate startDate = null;
        LocalDate endDate = null;


        try {
            if (discountStr != null && !discountStr.isBlank()) {
                discount = new BigDecimal(discountStr);
            }
        } catch (NumberFormatException e) {
            model.addAttribute("discountError", "Mức giảm phải là số hợp lệ");
        }


        try {
            if (startStr != null && !startStr.isBlank()) {
                startDate = LocalDate.parse(startStr);
            }
            if (endStr != null && !endStr.isBlank()) {
                endDate = LocalDate.parse(endStr);
            }
        } catch (DateTimeParseException e) {
            model.addAttribute("dateError", "Định dạng ngày không hợp lệ");
        }

        List<Promotion> promotions =
                promotionService.search(title, discount, startDate, endDate);

        model.addAttribute("promotions", promotions);
        model.addAttribute("title", title);
        model.addAttribute("discount", discountStr);
        model.addAttribute("startDate", startStr);
        model.addAttribute("endDate", endStr);
        model.addAttribute("message", message);

        return "list";
    }

    // tạo mới promotion
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("promotion", new Promotion());
        return "form";
    }

    @PostMapping("/new")
    public String doCreate(@Valid @ModelAttribute("promotion") Promotion promotion,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        validateDates(promotion, bindingResult);

        if (bindingResult.hasErrors()) {
            return "form";
        }

        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("message", "Thêm khuyến mãi thành công!");
        return "redirect:/promotion";
    }

    // edit
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id,
                           Model model) {
        Promotion promotion = promotionService.findById(id);
        model.addAttribute("promotion", promotion);
        return "form";
    }

    // update
    @PostMapping("/{id}/edit")
    public String doUpdate(@PathVariable("id") Long id,
                           @Valid @ModelAttribute("promotion") Promotion promotion,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        promotion.setId(id);
        validateDates(promotion, bindingResult);

        if (bindingResult.hasErrors()) {
            return "form";
        }

        promotionService.save(promotion);
        redirectAttributes.addFlashAttribute("message", "Cập nhật khuyến mãi thành công!");
        return "redirect:/promotion";
    }

    // xóa
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id,
                         RedirectAttributes redirectAttributes) {

        promotionService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Đã xóa khuyến mãi!");
        return "redirect:/promotion";
    }

    private void validateDates(Promotion promotion, BindingResult bindingResult) {
        if (promotion.getStartDate() != null && promotion.getEndDate() != null) {
            if (!promotion.getEndDate().isAfter(promotion.getStartDate())) {
                bindingResult.rejectValue("endDate",
                        "promotion.date.invalid",
                        "Ngày kết thúc phải sau ngày bắt đầu ít nhất 1 ngày");
            }
        }
    }
}