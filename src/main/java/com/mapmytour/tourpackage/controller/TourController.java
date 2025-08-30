package com.mapmytour.tourpackage.controller;

import com.mapmytour.tourpackage.dto.TourDto;
import com.mapmytour.tourpackage.entity.Tour;
import com.mapmytour.tourpackage.service.TourService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/tours")
public class TourController {
    private TourService tourService;

    @PostMapping
    public ResponseEntity<TourDto> createTourPackage(@Valid @RequestBody TourDto tourDto) {
        TourDto savedTourDto = tourService.createTourPackage(tourDto);
        return new ResponseEntity<>(savedTourDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TourDto>> getAllTourPackages() {
        List<TourDto> tours = tourService.listAllTourPackages();
        return ResponseEntity.ok(tours);
    }

    @GetMapping("{id}")
    public ResponseEntity<TourDto> getTourPackageById(@PathVariable("id") Long tourId) {
        TourDto tourDto = tourService.getTourPackageById(tourId);
        return ResponseEntity.ok(tourDto);
    }
}
