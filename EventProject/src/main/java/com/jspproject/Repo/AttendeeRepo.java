package com.jspproject.Repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jspproject.Entiyt.Attendee;

public interface AttendeeRepo extends  JpaRepository<Attendee, Integer>
{
	Optional<List<Attendee>> getAttendeeByContact(Long contact);
	
	 
	@Query("SELECT r.attendee FROM Registration r WHERE r.event.id = :eventId")
	List<Attendee> getAttendeeByEventId(@Param("eventId") Integer eventId);

}
