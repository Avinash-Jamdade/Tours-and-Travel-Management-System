package com.travelmanagement.services;

import com.travelmanagement.models.Booking;
import com.travelmanagement.repos.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository repo;

    @Override
    public Booking create(Booking booking) {
        booking.setCreatedAt(java.time.LocalDateTime.now());
        return repo.save(booking);
    }

    @Override
    public Optional<Booking> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<Booking> findByCustomerId(Long customerId) {
        return repo.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> findAll() {
        return repo.findAll();
    }

    @Override
    public Booking updateStatus(Long id, String status) {
        Booking b = repo.findById(id).orElseThrow(() -> new RuntimeException("Booking not found"));
        b.setStatus(status);
        return repo.save(b);
    }
}