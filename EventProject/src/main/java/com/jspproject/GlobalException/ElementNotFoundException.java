package com.jspproject.GlobalException;

@SuppressWarnings("serial")
public class ElementNotFoundException extends RuntimeException
{
	public ElementNotFoundException(String message)
	{
		super(message);
	}

}
