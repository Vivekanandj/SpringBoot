package com.jspproject.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jspproject.Entiyt.Venue;



public interface VenueRepo extends JpaRepository<Venue, Integer>{
	List<Venue> findByLocation(String location);
	
}
