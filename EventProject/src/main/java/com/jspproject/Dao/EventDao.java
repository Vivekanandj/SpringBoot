package com.jspproject.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jspproject.Entiyt.Event;
import com.jspproject.Entiyt.Organizer;
import com.jspproject.GlobalException.ElementNotFoundException;
import com.jspproject.Repo.EventRepo;

@Repository
public class EventDao {
	
	@Autowired
	EventRepo eventRepo;
	@Autowired
	AttendeeDao attendeeDao;
	
	public Event createEvent(Event event)
	{
		return eventRepo.save(event);
	}
	 public List<Event> getAllEvent() {
	     return eventRepo.findAll();
	  }
	 
	 public Optional<Event> getEventById(Integer id) 
	 {
	     return eventRepo.findById(id);
	 }

	 public Event updateEvent(Integer id,Event event) 
	 {
		 return eventRepo.save(event);
	 }
	 
	 public String deleteEvent(Integer id) {
		    Optional<Event> optional = eventRepo.findById(id);
		    if (optional.isPresent()) {
		        eventRepo.deleteById(id);
		        return "deleted event sucessfull";
		    }
		    else
		    	throw new ElementNotFoundException("not found");
		}
	 public Page<Event> getEventsByPaginationAndSorting(int pageNumber, int pageSize, String field) {
			return eventRepo.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
		}

		public List<Event> getEventsByOrganizer(Organizer organizer) {
			return eventRepo.findByOrganizer(organizer);  
		}
		public List<Event>getEventByVenueId(Integer id)
		{
			return eventRepo.getEventByVenueId(id);
		}
	
}
