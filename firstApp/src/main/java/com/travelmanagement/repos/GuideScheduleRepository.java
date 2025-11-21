package com.travelmanagement.repos;

import com.travelmanagement.models.GuideSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuideScheduleRepository extends JpaRepository<GuideSchedule, Long> {
    List<GuideSchedule> findByGuideId(Long guideId);
}
