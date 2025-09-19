package com.jspproject.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.jspproject.Entiyt.Organizer;
import com.jspproject.Repo.OrganizerRepo;

@Repository
public class OrganizerDao 
{
	@Autowired
	OrganizerRepo organizerRepo;
	public Organizer addOrganizer(Organizer organizer)
	{
		return organizerRepo.save(organizer);
	}
	public List<Organizer> getAllOrganizer()
	{
		return organizerRepo.findAll();
	}
	public Optional<Organizer> getOrganizer(Integer id)
	{
		return organizerRepo.findById(id);
	}
	public Organizer updateOrganizer(Organizer organizer)
	{
		return organizerRepo.save(organizer);
	}
	public String deleteOrganizer(Integer id)
	{
		organizerRepo.deleteById(id);
		return "deleted by id";
	}
	public Page<Organizer>getOrganizerBypaginationAndSort(int pageNumber,int pageSize,String field)
	{
		return organizerRepo.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).descending()));
	}
}
