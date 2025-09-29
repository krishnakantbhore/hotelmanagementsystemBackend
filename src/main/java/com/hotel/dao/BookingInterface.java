package com.hotel.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.model.Booking;

@Repository
public interface BookingInterface extends JpaRepository<Booking, Integer> {

}
