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
import com.jspproject.Entiyt.Organizer;
import com.jspproject.Service.OrganizerService;

@RestController
@RequestMapping("/organizer")
public class OrganizerController
{
	@Autowired
	OrganizerService organizerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Organizer>>addOrganizer(@RequestBody Organizer organizer)
	{
		return organizerService.addOrganizer(organizer);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Organizer>>>getAllOrganizer()
	{
		return organizerService.getAllOrganizer();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Organizer>>getOrganizer(@PathVariable Integer id)
	{
		return organizerService.getOrganizer(id);
	}
	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Organizer>>updateOrganizer(@PathVariable Integer id,@RequestBody Organizer organizer)
	{
		return organizerService.updateOrganizer(id,organizer);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>>deleteOrganizer(@PathVariable Integer id)
	{
		return organizerService.deleteOrganizer(id);
	}
	@GetMapping("/pagination/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<List<Organizer>>>getOrganizerBypaginationAndSort
	(@PathVariable int pageNumber, @PathVariable int pageSize,@PathVariable String field)
	{
		return organizerService.getOrganizerBypaginationAndSort(pageNumber, pageSize, field);
	}
}
