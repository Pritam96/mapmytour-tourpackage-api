package com.mapmytour.tourpackage.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TourDto {

    private Long id;

    private String image;

    private Integer discountInPercentage;

    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Duration is required")
    private String duration;

    @NotNull(message = "Actual price is required")
    private BigDecimal actualPrice;

    @NotNull(message = "Discounted price is required")
    private BigDecimal discountedPrice;
}
