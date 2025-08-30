package com.mapmytour.tourpackage.service.impl;
import com.mapmytour.tourpackage.dto.TourDto;
import com.mapmytour.tourpackage.entity.Tour;
import com.mapmytour.tourpackage.exception.ResourceNotFoundException;
import com.mapmytour.tourpackage.mapper.TourMapper;
import com.mapmytour.tourpackage.repository.TourRepository;
import com.mapmytour.tourpackage.service.TourService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TourServiceImpl implements TourService {

    private TourRepository tourRepository;

    @Override
    public TourDto createTourPackage(TourDto tourDto) {
        Tour tour = TourMapper.mapToTour(tourDto);
        Tour savedTour = tourRepository.save(tour);
        return TourMapper.mapToTourDto(savedTour);
    }

    @Override
    public List<TourDto> listAllTourPackages() {
        List<Tour> tours = tourRepository.findAll();
        return tours.stream().map((tour) -> TourMapper.mapToTourDto(tour)).collect(Collectors.toList());
    }

    @Override
    public TourDto getTourPackageById(Long tourId) {
        Tour tour = tourRepository.findById(tourId).orElseThrow(() -> new ResourceNotFoundException("Package not found with given id: " + tourId));
        return TourMapper.mapToTourDto(tour);
    }
}
