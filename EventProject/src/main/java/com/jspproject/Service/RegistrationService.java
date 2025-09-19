package com.jspproject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspproject.Dao.RegistrationDao;
import com.jspproject.Dto.ResponseStructure; 
import com.jspproject.Entiyt.Registration;
import com.jspproject.GlobalException.ElementNotFoundException;
import com.jspproject.GlobalException.IdNotFoundException;

@Service
public class RegistrationService
{
	@Autowired
	RegistrationDao registrationDao;
	
	public ResponseEntity<ResponseStructure<Registration>>createRegistration(Registration registration)
	{
		ResponseStructure<Registration>response=new ResponseStructure<>();
		response.setMessage("creaded Registration");
		response.setStatus(HttpStatus.CREATED.value());
		response.setData(registrationDao.createRegistration(registration));
		return new ResponseEntity<ResponseStructure<Registration>>(response,HttpStatus.CREATED);
	}	
	public ResponseEntity<ResponseStructure<List<Registration>>> getAllRegistrations() {
	    ResponseStructure<List<Registration>> response = new ResponseStructure<>();
	    List<Registration> registrations = registrationDao.getAllRegistrations();

	    response.setMessage("All registrations fetched successfully");
	    response.setStatus(HttpStatus.OK.value());
	    response.setData(registrations);

	    return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	 public ResponseEntity<ResponseStructure<Registration>> getRegistrationById(Integer id) {
	        Optional<Registration> optional = registrationDao.getRegistrationById(id);
	        ResponseStructure<Registration> response = new ResponseStructure<>();

	        if (optional.isPresent()) {
	            response.setMessage("Registration fetched successfully");
	            response.setStatus(HttpStatus.OK.value());
	            response.setData(optional.get());
	            return new ResponseEntity<>(response, HttpStatus.OK);
	        }
	        else
	        	throw new ElementNotFoundException("no element in db");
	
	 		}
	 
	 
	 public ResponseEntity<ResponseStructure<String>> cancelRegistration(Integer id) {
	        Optional<Registration> optional = registrationDao.getRegistrationById(id);
	        ResponseStructure<String> response = new ResponseStructure<>();

	        if (optional.isPresent()) {
	            registrationDao.deleteRegistration(optional.get());
	            response.setMessage("Registration cancelled successfully");
	            response.setStatus(HttpStatus.OK.value());
	            response.setData("Registration with ID " + id + " has been removed");
	            return new ResponseEntity<>(response, HttpStatus.OK);
	
	        }
	        else
	        	throw new IdNotFoundException("not found id to delete ");
	 }
	 
	  public ResponseEntity<ResponseStructure<List<Registration>>> getRegistrationsByEventId(Integer eventId) {
	        List<Registration> list = registrationDao.getRegistrationsByEventId(eventId);
	        ResponseStructure<List<Registration>> response = new ResponseStructure<>();

	        if (!list.isEmpty()) {

	            response.setMessage("Registrations fetched successfully for event ID: " + eventId);
	            response.setStatus(HttpStatus.OK.value());
	            response.setData(list);
	            return new ResponseEntity<>(response, HttpStatus.OK);
	        }
	        else
	        	throw new ElementNotFoundException("no event found");
	  }
	
	
	  public ResponseEntity<ResponseStructure<List<Registration>>>getRegistrationByAttendeeId(Integer attendeeId)
	  {
		  List<Registration>opt=registrationDao.getRegistrationByAttendeeId(attendeeId);
		  ResponseStructure<List<Registration>>response=new ResponseStructure<>();
		  if(!opt.isEmpty())
		  {
			  response.setMessage("fetched regestration based on attendee");
			  response.setStatus(HttpStatus.OK.value());
			  response.setData(opt);
			  return new  ResponseEntity<ResponseStructure<List<Registration>>>(response,HttpStatus.OK);
		  }
		  else
			  throw new ElementNotFoundException("no regestree found");
	  }
	
}
