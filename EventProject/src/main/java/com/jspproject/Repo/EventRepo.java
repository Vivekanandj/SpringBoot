package com.jspproject.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jspproject.Entiyt.Event;
import com.jspproject.Entiyt.Organizer;

public interface EventRepo extends JpaRepository<Event, Integer>
{
	List<Event> findByOrganizer(Organizer organizer);
	
	@Query("SELECT e FROM Event e WHERE e.venue.id = :id")
	List<Event> getEventByVenueId(@Param("id") Integer id);
}
