package com.travelmanagement.services;

import com.travelmanagement.models.TourPackage;

import java.util.List;
import java.util.Optional;

public interface TourPackageService {
    TourPackage create(TourPackage pack);
    TourPackage update(Long id, TourPackage pack);
    void delete(Long id);
    Optional<TourPackage> findById(Long id);
    List<TourPackage> findAll();
    List<TourPackage> findByGuideId(Long guideId);
}
