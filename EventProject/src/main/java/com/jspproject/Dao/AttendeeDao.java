package com.jspproject.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jspproject.Entiyt.Attendee;
import com.jspproject.Repo.AttendeeRepo;

@Repository
public class AttendeeDao {
	@Autowired
	AttendeeRepo attendeeRepo;
	
	public Attendee regesterAttendee( Attendee attendee)
	{
		return attendeeRepo.save(attendee);
	}
	public List<Attendee> getAllAttendee()
	{
		return attendeeRepo.findAll();
	}
	public Optional<Attendee> getAttendeeById(Integer id)
	{
		return attendeeRepo.findById(id);
	}
	public Attendee updateAttendee(Attendee attendee)
	{
		return attendeeRepo.save(attendee);
	}
	public String deleteAttendee(Integer id)
	{
		attendeeRepo.deleteById(id);
		return "deleted by id";
	}
	public Optional<List<Attendee>> getAttendeeByContact(Long contact)
	{
		return attendeeRepo.getAttendeeByContact(contact);
	}
	public Page<Attendee> getAttendeeBypaginationAndSort(int pageNumer,int pageSize,String field)
	{
		return attendeeRepo.findAll(PageRequest.of(pageNumer, pageSize,Sort.by(field)));
	}
	public List<Attendee> getAttendeeByEventId(Integer eventIdd) {
		return attendeeRepo.getAttendeeByEventId(eventIdd);
	}
	
}
