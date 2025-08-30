package com.mapmytour.tourpackage.service;

import com.mapmytour.tourpackage.dto.TourDto;

import java.util.List;

public interface TourService {
    TourDto createTourPackage(TourDto tourDto);
    List<TourDto> listAllTourPackages();
    TourDto getTourPackageById(Long tourId);
}
