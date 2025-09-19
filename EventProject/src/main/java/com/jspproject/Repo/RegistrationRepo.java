package com.jspproject.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jspproject.Entiyt.Registration;

public interface RegistrationRepo extends JpaRepository<Registration, Integer>
{
	List<Registration> findByEventId(Integer eventId);
	List<Registration> findByAttendeeId(Integer attendeeId);
}
 