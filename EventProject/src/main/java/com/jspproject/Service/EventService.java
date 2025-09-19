package com.jspproject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspproject.Dao.AttendeeDao;
import com.jspproject.Dao.EventDao;
import com.jspproject.Dao.OrganizerDao;
import com.jspproject.Dao.VenueDao;
import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Attendee;
import com.jspproject.Entiyt.Event;
import com.jspproject.Entiyt.Organizer;
import com.jspproject.Entiyt.Venue;
import com.jspproject.GlobalException.ElementNotFoundException;
import com.jspproject.GlobalException.IdNotFoundException;

@Service
public class EventService 
{
	@Autowired
	EventDao eventDao;
	
	@Autowired
	OrganizerDao organizerDao;
	
	@Autowired
	VenueDao venueDao;
	
	@Autowired
	AttendeeDao attendeeDao;
	
	 public ResponseEntity<ResponseStructure<Event>>createEvent(Event event){
		 
		 Optional<Venue> optionalVenue = venueDao.getVenueById(event.getVenue().getId());
		 
	        if (!optionalVenue.isPresent()) 
	        {
	        	throw new IdNotFoundException("Venue id not found in event"); 
	        }
	        
	        Optional<Organizer>optionalOrganizer=organizerDao.getOrganizer(event.getOrganizer().getId());
	        if (!optionalOrganizer.isPresent()) 
	        {
	        	throw new IdNotFoundException("Venue id not found in event"); 
	        }
	        
	        Event event1 = eventDao.createEvent(event);
	        
	        ResponseStructure<Event> response = new ResponseStructure<>();
	        response.setMessage("Event created successfully");
	        response.setStatus(HttpStatus.CREATED.value());
	        response.setData(event1);

	        return new ResponseEntity<ResponseStructure<Event>>(response, HttpStatus.CREATED);
	 		}

	 		public ResponseEntity<ResponseStructure<List<Event>>> getAllEvent() {
	        ResponseStructure<List<Event>> response = new ResponseStructure<>();
	        List<Event> list = eventDao.getAllEvent();
	        response.setMessage("All events fetched successfully");
	        response.setStatus(HttpStatus.OK.value());
	        response.setData(list);
	        return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	        }
	 		  public ResponseEntity<ResponseStructure<Event>> getEventById(Integer id) {
	 		        Optional<Event> optional = eventDao.getEventById(id);

	 		        if (optional.isPresent()) {
	 		            ResponseStructure<Event> response = new ResponseStructure<>();
	 		            response.setMessage("Event found");
	 		            response.setStatus(HttpStatus.OK.value());
	 		            response.setData(optional.get());
	 		            return new ResponseEntity<>(response, HttpStatus.OK);
	 		        } else {
	 		            throw new IdNotFoundException("Event ID " + id + " not found");
	 		        }
	 		    }
	 		  
	 		 public ResponseEntity<ResponseStructure<Event>> updateEvent(Integer id,Event event) {
	 		        Optional<Event> optional = eventDao.getEventById(id);
	 		       ResponseStructure<Event>response=new ResponseStructure<>();
	 		       if(optional.isPresent())
	 		       {
	 		    	  Event exist=optional.get();
	 		    	  exist.setTitle(event.getTitle());
	 		    	  exist.setDescription(event.getDescription());
	 		    	  exist.setEventDate(event.getEventDate());
	 		    	  
	 		    	 Event updated = eventDao.updateEvent(id, exist);
	 		    	 
	 		    	 response.setMessage("Event updated successfully");
	 		    	 response.setStatus(HttpStatus.OK.value());
	 		         response.setData(updated);
	 		        return new ResponseEntity<>(response, HttpStatus.OK);
	 		       }
	 		       	throw new IdNotFoundException("Event ID " + id + " not found");
	 		 	   }
	 		public ResponseEntity<ResponseStructure<String>> deleteEvent(Integer id) {
	 		    Optional<Event> optional = eventDao.getEventById(id);
	 		    ResponseStructure<String> response = new ResponseStructure<>();

	 		    if (optional.isPresent()) {
	 		        eventDao.deleteEvent(optional.get().getId());  
	 		        response.setMessage("Event deleted successfully");
	 		        response.setStatus(HttpStatus.OK.value());
	 		        response.setData("Deleted Event ID: " + id);
	 		        return new ResponseEntity<>(response, HttpStatus.OK);
	 		    	}
	 		    else 
	 		    {
	 		        throw new IdNotFoundException("Event ID " + id + " not found");
	 		    }
	 		}
	 		
	 		public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventId(Integer eventId){
	 			ResponseStructure<List<Attendee>>response=new ResponseStructure<>();
	 			Optional<Event>opt=eventDao.getEventById(eventId);
	 			if(opt.isPresent())
	 			{
	 				List<Attendee>attendeeList=attendeeDao.getAttendeeByEventId(eventId);
		 			response.setMessage("attentee list to attend event");
		 			response.setStatus(HttpStatus.OK.value());
		 			response.setData(attendeeList);
		 			return new  ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
	 			}
	 			else
	 				throw new ElementNotFoundException("no attendee in this event");
	 		}
	 		public ResponseEntity<ResponseStructure<List<Event>>> getEventsByOrganizerId(Integer id) {
	 			ResponseStructure<List<Event>> response = new ResponseStructure<List<Event>>();    
	 			Optional<Organizer> organizer = organizerDao.getOrganizer(id);
	 			if(organizer.isPresent()) {
	 				List<Event> events = eventDao.getEventsByOrganizer(organizer.get());
	 				if(!events.isEmpty()) {
	 					response.setStatus(HttpStatus.OK.value());
	 					response.setMessage("Events for organizer fetched successfully");
	 					response.setData(events);
	 					return new ResponseEntity<ResponseStructure<List<Event>>>(response, HttpStatus.OK);
	 				}
	 				throw new ElementNotFoundException("no event by this organizer");
	 			}
	 			throw new IdNotFoundException("no organizer with this id");
	 		}
	 		public ResponseEntity<ResponseStructure<List<Event>>> getEventByVenueId(Integer id) {
	 		    List<Event> events = eventDao.getEventByVenueId(id);

	 		    ResponseStructure<List<Event>> response = new ResponseStructure<>();
	 		    response.setMessage("Events fetched by venue ID");
	 		    response.setStatus(HttpStatus.OK.value());
	 		    response.setData(events);

	 		    return new ResponseEntity<>(response, HttpStatus.OK);
	 		}
}