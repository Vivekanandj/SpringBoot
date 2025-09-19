package com.jspproject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspproject.Dao.VenueDao;
import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Venue;
import com.jspproject.GlobalException.ElementNotFoundException;
import com.jspproject.GlobalException.IdNotFoundException;
import com.jspproject.Repo.VenueRepo;


@Service
public class VenueService
{
	@Autowired
	VenueDao venueDao;
	@Autowired
	VenueRepo venueRepo;
	
	 public ResponseEntity<ResponseStructure<Venue>> addVenue(Venue venue)
	{
		ResponseStructure<Venue> response=new ResponseStructure<Venue>();
		response.setMessage("Venue added");
		response.setStatus(HttpStatus.OK.value());
		response.setData(venueDao.addVenue(venue));
		return new  ResponseEntity<ResponseStructure<Venue>>(response,HttpStatus.OK);
	}
	

	 public ResponseEntity<ResponseStructure<List<Venue>>> fetchVenue() 
	{
		 
		ResponseStructure<List<Venue>> response=new ResponseStructure<List<Venue>>();
		List<Venue> venue=venueDao.fetchVenue();
		if(!venue.isEmpty())
		{
			response.setMessage("Venues fetched ");
			response.setStatus(HttpStatus.OK.value());
			response.setData(venue);
			return new  ResponseEntity<ResponseStructure<List<Venue>>>(response,HttpStatus.OK);
		}
		
		else
			throw new ElementNotFoundException("element not found");
	}
	  
	
	 public ResponseEntity<ResponseStructure<Venue>> getVenueById( Integer id)
	 {
		 ResponseStructure<Venue>response=new ResponseStructure<Venue>();
		 Optional<Venue>venue=venueDao.getVenueById(id);
		 if(!venue.isEmpty())
		 {
			response.setMessage("fetched by id");
			response.setStatus(HttpStatus.OK.value());
			response.setData(venue.get());
			return new ResponseEntity<ResponseStructure<Venue>>(response,HttpStatus.OK);
		 }
		 else
			  throw new IdNotFoundException("id not font");
	 }
	 
	 public ResponseEntity<ResponseStructure<Venue>>updateVenue(Integer id,Venue venue)
	 { 
		 ResponseStructure<Venue>response=new ResponseStructure<Venue>();
		 Optional<Venue>optional=venueDao.getVenueById(id);
		 if(optional.isPresent())
		 {
			Venue existing=optional.get(); 
			existing.setName(venue.getName());
	        existing.setLocation(venue.getLocation());
	        existing.setCapacity(venue.getCapacity());

			Venue updatedvenue=venueDao.updateVenue(existing);
			
			response.setMessage("update sucessfully");
			response.setStatus(HttpStatus.OK.value());
			response.setData(updatedvenue);
			return new ResponseEntity<ResponseStructure<Venue>>(response,HttpStatus.OK);
		 }
		 else
			  throw new IdNotFoundException("id not font");
	 }
	 
	 public ResponseEntity<ResponseStructure<String>>deleteVenue(Integer id)
	 {
		 ResponseStructure<String>response=new ResponseStructure<String>();
		 Optional<Venue>optional=venueDao.getVenueById(id);
		 if(optional.isPresent())
		 {
			 venueDao.deleteVenue(id);
			 response.setMessage("deleted sucess");
			 response.setStatus(HttpStatus.OK.value());
			 response.setData("Venue with id"+id+"has deleted");
			 return new ResponseEntity<>(response,HttpStatus.OK);
		 }
		 else 
			 throw new IdNotFoundException("id not font");
	 }
	 
	 public ResponseEntity<ResponseStructure<List<Venue>>> getVenueByLocation(String location) {
	        ResponseStructure<List<Venue>> response = new ResponseStructure<>();
	        List<Venue> venues = venueDao.getVenueByLocation(location);

	        response.setMessage("Fetched venues by location");
	        response.setStatus(HttpStatus.OK.value());
	        response.setData(venues);

	        return ResponseEntity.ok(response);
	    }

	 public ResponseEntity<ResponseStructure<List<Venue>>> getPaginatedAndSortedVenues(int pageNumber, int pageSize, String field) {
		    Page<Venue> page = venueDao.getPaginatedAndSortedVenues(pageNumber, pageSize, field);
		    List<Venue> venues = page.getContent();

		    ResponseStructure<List<Venue>> response = new ResponseStructure<>();
		    response.setMessage("Venues fetched with pagination and sorted by " + field);
		    response.setStatus(HttpStatus.OK.value());
		    response.setData(venues);

		    return new ResponseEntity<>(response, HttpStatus.OK);
		}
}


