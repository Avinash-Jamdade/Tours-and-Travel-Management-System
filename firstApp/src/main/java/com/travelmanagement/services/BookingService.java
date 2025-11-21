package com.travelmanagement.services;

import com.travelmanagement.models.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    Booking create(Booking booking);
    Optional<Booking> findById(Long id);
    List<Booking> findByCustomerId(Long customerId);
    List<Booking> findAll();
    Booking updateStatus(Long id, String status);
}
