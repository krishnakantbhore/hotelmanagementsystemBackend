package com.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.model.Booking;
import com.hotel.service.BookingService;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	BookingService service;

	@GetMapping("/")
	public String sayHello() {
		return "hello";
	}
	
	@PostMapping("/save")
	public Booking saveData(@RequestBody Booking data) {
		return service.saveData(data);
	}
}
