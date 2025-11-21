package com.travelmanagement.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDate;
    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class TourPackage {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String title;

        @Column(length = 2000)
        private String description;

        private BigDecimal price;

        private int seatsAvailable;

        private LocalDate startDate;

        private LocalDate endDate;

        // Assign Guide
        @ManyToOne
        private User assignedGuide;

        private String imageUrl; // optional
    }