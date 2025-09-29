package com.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.dao.BookingInterface;
import com.hotel.model.Booking;

@Service
public class BookingService {

	@Autowired
	BookingInterface repository;
	
	public Booking saveData(Booking data) {
		return repository.save(data);
	}
}
