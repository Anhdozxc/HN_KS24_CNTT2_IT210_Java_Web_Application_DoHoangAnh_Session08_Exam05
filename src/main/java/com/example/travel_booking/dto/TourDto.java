// typeMismatch.tour.startDate=Ngày khởi hành không đúng định dạng yyyy-MM-dd
// typeMismatch.tour.endDate=Ngày kết thúc không đúng định dạng yyyy-MM-dd
// typeMismatch.java.math.BigDecimal=Giá tiền phải là số hợp lệ

package com.example.travel_booking.dto;
import com.example.travel_booking.validation.ValidTourBusinessRules;
import com.example.travel_booking.validation.ValidTourCode;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

@ValidTourBusinessRules
public class TourDto {

    @NotBlank(message = "Mã tour không được để trống")
    @ValidTourCode
    private String tourCode;

    @NotNull(message = "Giá người lớn không được để trống")
    @DecimalMin(value = "0.01", message = "Giá người lớn phải lớn hơn 0")
    private BigDecimal adultPrice;

    @NotNull(message = "Giá trẻ em không được để trống")
    @DecimalMin(value = "0.01", message = "Giá trẻ em phải lớn hơn 0")
    private BigDecimal childPrice;

    @NotNull(message = "Ngày khởi hành không được để trống")
    @FutureOrPresent(message = "Ngày khởi hành phải từ hôm nay trở đi")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @NotNull(message = "Ngày kết thúc không được để trống")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public BigDecimal getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(BigDecimal adultPrice) {
        this.adultPrice = adultPrice;
    }

    public BigDecimal getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(BigDecimal childPrice) {
        this.childPrice = childPrice;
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
}

