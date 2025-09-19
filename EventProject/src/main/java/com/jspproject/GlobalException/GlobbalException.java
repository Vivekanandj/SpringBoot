package com.jspproject.GlobalException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.jspproject.Dto.ResponseStructure;

@ControllerAdvice
public class GlobbalException  extends ResponseEntityExceptionHandler
{
	@ExceptionHandler(ElementNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> 
	handelElementNotFoundException(ElementNotFoundException exception)
	{
		ResponseStructure<String>response=new ResponseStructure<String>();
		response.setMessage("elements not fount");
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setData(exception.getMessage());
		return new ResponseEntity<ResponseStructure<String>> 
		(response,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>>
	handleIdNotFoundException(IdNotFoundException exception)
	{
		ResponseStructure<String>response=new ResponseStructure<String>();
		response.setMessage("no data as this id matches");
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setData(exception.getMessage());
		return new ResponseEntity<ResponseStructure<String>>
		(response,HttpStatus.NOT_FOUND);
	}
}
