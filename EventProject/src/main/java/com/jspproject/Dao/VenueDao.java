package com.jspproject.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jspproject.Entiyt.Venue;
import com.jspproject.Repo.EventRepo;
import com.jspproject.Repo.VenueRepo;


@Repository
public class VenueDao 
{
	@Autowired
	VenueRepo venueRepo;
	@Autowired
	EventRepo eventRepo;
	
	public Venue addVenue(Venue venue)
	{
		return venueRepo.save(venue);
	}
	public List<Venue> findVenue(){
		return venueRepo.findAll();
	}
	
	public List<Venue> fetchVenue()
	{
		return venueRepo.findAll();
	}
	
	public Optional<Venue> getVenueById(Integer id)
	{
		return venueRepo.findById(id);
	}
	
	public Venue updateVenue(Venue venue) {
		return venueRepo.save(venue);
	}
	
	public String deleteVenue(Integer id)
	{
		venueRepo.deleteById(id);
		return "dlted sucess with id";
	}
	public List<Venue>getVenueByLocation(String location)
	{
		return venueRepo.findByLocation(location);
	}
	public Page<Venue> getPaginatedAndSortedVenues(int pageNumber, int pageSize, String field) {
	    PageRequest pageable = PageRequest.of(pageNumber, pageSize, Sort.by(field).descending());
	    return venueRepo.findAll(pageable);
	}
}
