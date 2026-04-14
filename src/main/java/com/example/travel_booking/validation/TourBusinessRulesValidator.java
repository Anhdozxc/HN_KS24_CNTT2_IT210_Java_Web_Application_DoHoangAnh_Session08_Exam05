package com.example.travel_booking.validation;

import com.example.travel_booking.dto.TourDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;
import java.time.LocalDate;

public class TourBusinessRulesValidator implements ConstraintValidator<ValidTourBusinessRules, TourDto> {

    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        // Null object để annotation @NotNull ở field xử lý, tránh báo lỗi trùng.
        if (value == null) {
            return true;
        }

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        BigDecimal adultPrice = value.getAdultPrice();
        BigDecimal childPrice = value.getChildPrice();
        if (adultPrice != null && childPrice != null && childPrice.compareTo(adultPrice) > 0) {
            valid = false;
            // Gắn lỗi vào childPrice để hiện đúng dưới ô nhập của form.
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải nhỏ hơn hoặc bằng giá người lớn")
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();
        }

        LocalDate startDate = value.getStartDate();
        LocalDate endDate = value.getEndDate();
        if (startDate != null && endDate != null && !endDate.isAfter(startDate)) {
            valid = false;
            // endDate phải sau startDate, không cho phép bằng nhau.
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
        }

        return valid;
    }
}


