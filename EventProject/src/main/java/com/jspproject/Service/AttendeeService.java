package com.jspproject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspproject.Dao.AttendeeDao;
import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Attendee;
import com.jspproject.GlobalException.IdNotFoundException;

@Service
public class AttendeeService
{
	@Autowired
	AttendeeDao attendeeDao;
	
	public ResponseEntity<ResponseStructure<Attendee>>regesterAttendee(Attendee attendee)
	{
		ResponseStructure<Attendee>response=new ResponseStructure<>();
		response.setMessage("creaded Attendee");
		response.setStatus(HttpStatus.CREATED.value());
		response.setData(attendeeDao.regesterAttendee(attendee));
		return new ResponseEntity<ResponseStructure<Attendee>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Attendee>>>getAllAttendee()
	{
		ResponseStructure<List<Attendee>>response=new ResponseStructure<>();
		response.setMessage("creaded Attendee");
		response.setStatus(HttpStatus.OK.value());
		response.setData(attendeeDao.getAllAttendee());
		return new ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
	}
	public ResponseEntity<ResponseStructure<Attendee>>getAttendeeById(Integer id)
	{
		Optional<Attendee>optional=attendeeDao.getAttendeeById(id);
		ResponseStructure<Attendee>response=new ResponseStructure<>();
		if(optional.isPresent())
		{
			response.setMessage("deleted by id");
			response.setStatus(HttpStatus.OK.value());
			response.setData(optional.get());
			return new ResponseEntity<ResponseStructure<Attendee>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("not found id");
	}
	
	public ResponseEntity<ResponseStructure<Attendee>>updateAttendee(Integer id,Attendee attendee)
	{
		Optional<Attendee>optional=attendeeDao.getAttendeeById(id);
		ResponseStructure<Attendee>response=new ResponseStructure<>();
		if(optional.isPresent())
		{
			Attendee exist=optional.get();
			exist.setEmail(attendee.getEmail());
			exist.setName(attendee.getName());
			exist.setContact(attendee.getContact());
			
			response.setMessage("updated as per id");
			response.setStatus(HttpStatus.OK.value());
			response.setData(attendeeDao.updateAttendee(exist));
			return new ResponseEntity<ResponseStructure<Attendee>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("id not font");
	}
	@SuppressWarnings("unused")
	public ResponseEntity<ResponseStructure<String>>deleteAttendee(Integer id)
	{
		Optional<Attendee>opt=attendeeDao.getAttendeeById(id);
		ResponseStructure<String>response=new ResponseStructure<>();
		if(opt.isPresent())
		{
			Attendee exist=opt.get();
			attendeeDao.deleteAttendee(id);
			
			response.setMessage("delt by id");
			response.setStatus(HttpStatus.OK.value());
			response.setData("deleted by "+id+"as matched");
			return new  ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("id not font");
	}
	
	public ResponseEntity<ResponseStructure<List<Attendee>>>getAttendeeByContact(Long contact)
	{
		Optional<List<Attendee>>opt=attendeeDao.getAttendeeByContact(contact);
		if(opt.isPresent())
		{
			ResponseStructure<List<Attendee>>response=new ResponseStructure<>();
			response.setData(opt.get());
			response.setMessage("fetched list per contact");
			response.setStatus(HttpStatus.OK.value());
			return new  ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("no conyact fount");
	}
	public ResponseEntity<ResponseStructure<List<Attendee>>>getAttendeeBypaginationAndSort(int pageNumber,int pageSize,String field)
	{
		Page<Attendee>lis=attendeeDao.getAttendeeBypaginationAndSort(pageNumber, pageSize, field);
		List<Attendee> li=lis.getContent();
		ResponseStructure<List<Attendee>>response=new ResponseStructure<>();
		response.setMessage("pagination and sorted data");
		response.setStatus(HttpStatus.OK.value());
		response.setData(li);
		return new  ResponseEntity<ResponseStructure<List<Attendee>>>(response,HttpStatus.OK);
	}
}
