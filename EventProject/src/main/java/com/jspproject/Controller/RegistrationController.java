package com.jspproject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Registration;
import com.jspproject.Service.RegistrationService;

@RestController
@RequestMapping("/registration")
public class RegistrationController 
{
	@Autowired
	RegistrationService registrationService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Registration>>createRegistration(@RequestBody Registration registration)
	{
		return registrationService.createRegistration(registration);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistrations() {
	    return registrationService.getAllRegistrations();
	}
	
	 @GetMapping("/{id}")
	    public ResponseEntity<ResponseStructure<Registration>> getRegistrationById(@PathVariable Integer id) {
	        return registrationService.getRegistrationById(id);
	    }
	 
	 @DeleteMapping("/{id}")
	    public ResponseEntity<ResponseStructure<String>> cancelRegistration(@PathVariable Integer id) {
	        return registrationService.cancelRegistration(id);
	    }
	 

	    @GetMapping("/event/{eventId}")
	    public ResponseEntity<ResponseStructure<List<Registration>>> getByEventId(@PathVariable Integer eventId) {
	        return registrationService.getRegistrationsByEventId(eventId);
	    }
	    @GetMapping("/attendee/{attendeeId}")
	    public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationsByAttendeeId(@PathVariable Integer attendeeId) {
	        return registrationService.getRegistrationByAttendeeId(attendeeId);
	    }

}
