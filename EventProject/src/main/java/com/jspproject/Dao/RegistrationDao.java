package com.jspproject.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jspproject.Entiyt.Registration;
import com.jspproject.Repo.RegistrationRepo;

@Repository
public class RegistrationDao {

	@Autowired
	RegistrationRepo registrationrepo;
	
	public Registration createRegistration( Registration registration)
	{
		return registrationrepo.save(registration);
	}
	public List<Registration> getAllRegistrations() {
	    return registrationrepo.findAll();
	}
	
	 public Optional<Registration> getRegistrationById(Integer id) {
	        return registrationrepo.findById(id);
	    }
	 
	    public String deleteRegistration(Registration registration) {
	    	registrationrepo.delete(registration);
	    	return "Registration deleted";
	    }
	    
	    public List<Registration> getRegistrationsByEventId(Integer eventId) {
	        return registrationrepo.findByEventId(eventId);
	    }
	    public List<Registration>getRegistrationByAttendeeId(Integer attendeeId)
	    {
	    	return registrationrepo.findByAttendeeId(attendeeId);
	    }
}
