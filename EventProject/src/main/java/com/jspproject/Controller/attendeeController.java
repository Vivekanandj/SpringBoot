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
import com.jspproject.Service.AttendeeService;

@RestController
@RequestMapping("/attendee")
public class attendeeController 
{
	@Autowired
	AttendeeService attendeeService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Attendee>>regesterAttendee(@RequestBody Attendee attendee)
	{
		return attendeeService.regesterAttendee(attendee);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Attendee>>>getAllAttendee()
	{
		return attendeeService.getAllAttendee();
	}
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Attendee>>getAttendeeById(@PathVariable Integer id)
	{
		return attendeeService.getAttendeeById(id);
	}
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Attendee>>updateAttendee(@PathVariable Integer id,@RequestBody Attendee attendee)
	{
		return attendeeService.updateAttendee(id,attendee);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>>deleteAttendee(@PathVariable Integer id)
	{
		return attendeeService.deleteAttendee(id);
	}
	@GetMapping("/contact/{contact}") 
	public ResponseEntity<ResponseStructure<List<Attendee>>> getAttendeeByContact(@PathVariable Long contact) {
		return attendeeService.getAttendeeByContact(contact);
	}
	@GetMapping("/pagination/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<List<Attendee>>>getAttendeeBypaginationAndSort
	(@PathVariable int  pageNumber,@PathVariable int pageSize,@PathVariable String field)
	{
		return attendeeService.getAttendeeBypaginationAndSort(pageNumber, pageSize, field);
	}

	
}
