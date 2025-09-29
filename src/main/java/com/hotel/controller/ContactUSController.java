package com.hotel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotel.model.ContactUs;
import com.hotel.service.ContactUSService;

@RestController
@RequestMapping("/contactUs")
@CrossOrigin(origins = "http://localhost:5173")
public class ContactUSController {
	
	@Autowired
	ContactUSService service;
	
	@GetMapping("/")
	public String sayHello() {
		return "hello";
	}
	
	@PostMapping("/save")
	public ContactUs saveData(@RequestBody ContactUs data) {
		return service.saveData(data);
	}

}
