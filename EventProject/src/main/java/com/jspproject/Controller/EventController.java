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
import com.jspproject.Entiyt.Attendee;
import com.jspproject.Entiyt.Event;
import com.jspproject.Service.AttendeeService;
import com.jspproject.Service.EventService;

@RestController
@RequestMapping("/event")
public class EventController {

    @Autowired
    private EventService eventService;
    @Autowired
    AttendeeService attendeeService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Event>> createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }
    @GetMapping
    public ResponseEntity<ResponseStructure<List<Event>>> getAllEvent() {
        return eventService.getAllEvent();
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Event>> getEventById(@PathVariable Integer id) {
        return eventService.getEventById(id);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Event>> updateEvent(@PathVariable Integer id,@RequestBody Event event) 
    {
        return eventService.updateEvent(id, event);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteEvent(@PathVariable Integer id) {
        return eventService.deleteEvent(id);
    }

    @GetMapping("/attendee/{eventId}")
    public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByEventIdgetAttendeeByEventId(@PathVariable Integer eventId) {
        return eventService.getAttendeeByEventId(eventId);
    }
    
    @GetMapping("/organizer/{id}")
	public ResponseEntity<ResponseStructure<List<Event>>> getEventsByOrganizerId(@PathVariable int id) {
		return eventService.getEventsByOrganizerId(id);
	}
}
