package com.jspproject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Venue;
import com.jspproject.Service.VenueService;

@RestController
@RequestMapping("/venue")
public class VenueController
{
	@Autowired
	VenueService venueService;
	
	//Add Venue
	@PostMapping
	public ResponseEntity<ResponseStructure<Venue>> addVenue( @RequestBody  Venue venue)
	{
		return venueService.addVenue(venue) ;
	}
	
	//fetch venue
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Venue>>> fetchVenue()
	{
		return venueService.fetchVenue();
	}
	
	//fetch by id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Venue>>getVenueById(@PathVariable Integer id)
	{
		return venueService.getVenueById(id);
	}
	
	//update venue
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Venue>>updateVenue(@PathVariable Integer id, @RequestBody Venue venue)
	{
		return venueService.updateVenue(id, venue);
	}
	
	//delete
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>>deleteVenue(@PathVariable Integer id)
	{
		return venueService.deleteVenue(id);
	}
	// get venue by location
	   @GetMapping("/location/{location}")
	    public ResponseEntity<ResponseStructure<List<Venue>>> getVenueByLocation(@PathVariable String location) {
	        return venueService.getVenueByLocation(location);
	    }
	   //pagination and sorting
	   @GetMapping("/pagination/{pageNumber}/{pageSize}/{field}")
	   public ResponseEntity<ResponseStructure<List<Venue>>> getVenuesWithPaginationAndSort(
	           @PathVariable int pageNumber,
	           @PathVariable int pageSize,
	           @PathVariable String field) {
	       return venueService.getPaginatedAndSortedVenues(pageNumber, pageSize, field);
	   }
	
}
 