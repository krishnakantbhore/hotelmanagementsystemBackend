package com.hotel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotel.dao.ContactUSRepository;
import com.hotel.model.ContactUs;

@Service
public class ContactUSService {
	
	@Autowired
	ContactUSRepository repository;
	
	public ContactUs saveData(ContactUs data) {
	return repository.save(data);
	}

}
