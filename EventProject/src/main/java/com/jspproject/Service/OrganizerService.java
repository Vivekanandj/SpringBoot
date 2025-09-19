package com.jspproject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspproject.Dao.OrganizerDao;
import com.jspproject.Dto.ResponseStructure;
import com.jspproject.Entiyt.Organizer;
import com.jspproject.GlobalException.IdNotFoundException;

@Service
public class OrganizerService
{
	@Autowired
	OrganizerDao organizerDao;
	public ResponseEntity<ResponseStructure<Organizer>>addOrganizer(Organizer organizer)
	{
		ResponseStructure<Organizer>response=new ResponseStructure<Organizer>();
		response.setMessage("creaded organizer");
		response.setStatus(HttpStatus.CREATED.value());
		response.setData(organizerDao.addOrganizer(organizer));
		return new ResponseEntity<ResponseStructure<Organizer>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Organizer>>>getAllOrganizer()
	{
		ResponseStructure<List<Organizer>>response=new ResponseStructure<>();
		response.setMessage("creaded organizer");
		response.setStatus(HttpStatus.OK.value());
		response.setData(organizerDao.getAllOrganizer());
		return new ResponseEntity<ResponseStructure<List<Organizer>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Organizer>>getOrganizer(Integer id)
	{
		Optional<Organizer>optional=organizerDao.getOrganizer(id);
		ResponseStructure<Organizer>response=new ResponseStructure<>();
		if(optional.isPresent())
		{
			response.setMessage("deleted by id");
			response.setStatus(HttpStatus.OK.value());
			response.setData(optional.get());
			return new ResponseEntity<ResponseStructure<Organizer>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("not found id");
	}
	
	public ResponseEntity<ResponseStructure<Organizer>>updateOrganizer(Integer id,Organizer organizer)
	{
		Optional<Organizer>optional=organizerDao.getOrganizer(id);
		ResponseStructure<Organizer>response=new ResponseStructure<>();
		if(optional.isPresent())
		{
			Organizer exist=optional.get();
			exist.setEmail(organizer.getEmail());
			exist.setName(organizer.getName());
			exist.setId(organizer.getId());
			exist.setName(organizer.getOrganization());
			
			response.setMessage("updated as per id");
			response.setStatus(HttpStatus.OK.value());
			response.setData(organizerDao.updateOrganizer(exist));
			return new ResponseEntity<ResponseStructure<Organizer>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("id not font");
	}
	
	@SuppressWarnings("unused")
	public ResponseEntity<ResponseStructure<String>>deleteOrganizer(Integer id)
	{
		Optional<Organizer>opt=organizerDao.getOrganizer(id);
		ResponseStructure<String>response=new ResponseStructure<>();
		if(opt.isPresent())
		{
			Organizer exist=opt.get();
			organizerDao.deleteOrganizer(id);
			
			response.setMessage("delt by id");
			response.setStatus(HttpStatus.OK.value());
			response.setData("deleted by "+id+"as matched");
			return new  ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("id not font");
	}
	
	public ResponseEntity<ResponseStructure<List<Organizer>>>
	getOrganizerBypaginationAndSort(int pageNumber,int pageSize,String field)
	{
		ResponseStructure<List<Organizer>>response=new ResponseStructure<>();
		Page<Organizer>li=organizerDao.getOrganizerBypaginationAndSort(pageNumber, pageSize, field);
		
		List<Organizer> lis=li.getContent();
		response.setMessage("sorted format of paginationn");
		response.setStatus(HttpStatus.OK.value());
		response.setData(lis);
		return new ResponseEntity<ResponseStructure<List<Organizer>>>(response,HttpStatus.OK);
	}
}









