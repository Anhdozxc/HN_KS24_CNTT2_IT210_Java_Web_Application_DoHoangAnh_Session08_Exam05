package com.example.travel_booking.controller;

import com.example.travel_booking.dto.TourDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/tours")
public class TourController {

    // Hiển thị form tạo tour lần đầu.
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        if (!model.containsAttribute("tour")) {
            model.addAttribute("tour", new TourDto());
        }
        return "create-tour";
    }

    // Nhận dữ liệu submit, validate và trả lỗi về đúng field khi dữ liệu sai.
    @PostMapping("/create")
    public String createTour(@Valid @ModelAttribute("tour") TourDto tourDto,
                             BindingResult bindingResult,
                             RedirectAttributes redirectAttributes) {

        // Khi validation fail, trả về cùng view để giữ dữ liệu cũ + hiển thị lỗi ngay dưới field.
        if (bindingResult.hasErrors()) {
            return "create-tour";
        }

        // Demo cho bài học validation: chưa lưu DB, chỉ báo thành công.
        redirectAttributes.addFlashAttribute("successMessage", "Tạo tour thành công: " + tourDto.getTourCode());
        return "redirect:/tours/create";
    }
}


