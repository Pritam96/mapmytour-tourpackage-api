package com.mapmytour.tourpackage.mapper;

import com.mapmytour.tourpackage.dto.TourDto;
import com.mapmytour.tourpackage.entity.Tour;

public class TourMapper {
    // Tour JPA Entity to TourDto conversion
    public static TourDto mapToTourDto(Tour tour) {
        return new TourDto(
                tour.getId(),
                tour.getImage(),
                tour.getDiscountInPercentage(),
                tour.getTitle(),
                tour.getDescription(),
                tour.getDuration(),
                tour.getActualPrice(),
                tour.getDiscountedPrice()
        );
    }

    // TourDto to Tour JPA Entity conversion
    public static Tour mapToTour(TourDto tourDto) {
        return new Tour(
                tourDto.getId(),
                tourDto.getImage(),
                tourDto.getDiscountInPercentage(),
                tourDto.getTitle(),
                tourDto.getDescription(),
                tourDto.getDuration(),
                tourDto.getActualPrice(),
                tourDto.getDiscountedPrice()
        );
    }
}
