package com.example.travel_booking.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.regex.Pattern;

public class TourCodeValidator implements ConstraintValidator<ValidTourCode, String> {

    // Chỉ chấp nhận đúng 2 tiền tố và 5 chữ số phía sau.
    private static final Pattern TOUR_CODE_PATTERN = Pattern.compile("^(VN|INT)_\\d{5}$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            // Để @NotBlank xử lý trường hợp rỗng cho thông điệp rõ ràng hơn.
            return true;
        }
        return TOUR_CODE_PATTERN.matcher(value).matches();
    }
}

