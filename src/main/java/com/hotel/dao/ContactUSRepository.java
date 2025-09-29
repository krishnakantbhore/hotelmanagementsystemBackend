package com.hotel.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.model.ContactUs;

@Repository
public interface ContactUSRepository extends JpaRepository<ContactUs, Integer> {

}
