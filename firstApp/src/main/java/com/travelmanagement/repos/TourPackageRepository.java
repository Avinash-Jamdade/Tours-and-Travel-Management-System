package com.travelmanagement.repos;

import com.travelmanagement.models.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TourPackageRepository extends JpaRepository<TourPackage, Long> {
    List<TourPackage> findByAssignedGuideId(Long guideId);
}
