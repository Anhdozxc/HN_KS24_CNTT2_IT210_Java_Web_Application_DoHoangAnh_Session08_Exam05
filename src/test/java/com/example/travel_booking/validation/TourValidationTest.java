package com.example.travel_booking.validation;

import com.example.travel_booking.dto.TourDto;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TourValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = Validation.byDefaultProvider()
                .configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory()
                .getValidator();
    }

    @Test
    void shouldRejectInvalidTourCode() {
        TourDto dto = createValidDto();
        dto.setTourCode("ABC_12345");

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(violations.stream().anyMatch(v -> "tourCode".equals(v.getPropertyPath().toString())));
    }

    @Test
    void shouldRejectChildPriceGreaterThanAdultPrice() {
        TourDto dto = createValidDto();
        dto.setAdultPrice(new BigDecimal("1000000"));
        dto.setChildPrice(new BigDecimal("1200000"));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(violations.stream().anyMatch(v -> "childPrice".equals(v.getPropertyPath().toString())));
    }

    @Test
    void shouldRejectEndDateBeforeOrEqualStartDate() {
        TourDto dto = createValidDto();
        dto.setEndDate(dto.getStartDate());

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertTrue(violations.stream().anyMatch(v -> "endDate".equals(v.getPropertyPath().toString())));
    }

    @Test
    void shouldAcceptValidData() {
        TourDto dto = createValidDto();

        Set<ConstraintViolation<TourDto>> violations = validator.validate(dto);

        assertEquals(0, violations.size());
    }

    private TourDto createValidDto() {
        TourDto dto = new TourDto();
        // Bộ dữ liệu này là baseline hợp lệ để các test chỉ tập trung vào 1 lỗi cụ thể.
        dto.setTourCode("VN_12345");
        dto.setAdultPrice(new BigDecimal("1500000"));
        dto.setChildPrice(new BigDecimal("1000000"));
        dto.setStartDate(LocalDate.now().plusDays(1));
        dto.setEndDate(LocalDate.now().plusDays(3));
        return dto;
    }
}

