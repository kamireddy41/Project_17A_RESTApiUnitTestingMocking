package com.telusko.RESTApi1.service;

import java.time.LocalDateTime;

public class GreetingService implements IGreetingService {

	@Override
	public String generateGreeting() 
	{
		LocalDateTime dateTime = LocalDateTime.now();
		int hour=dateTime.getHour();
		String response=null;
		if(hour<12)
	
			response= "Hello! Have a great morning";
		
		else if(hour<16)
			response= "Hello!  Have a great Noon";
		
		else if(hour<20)
			response="Hello!  Have a great Evening";
		else
			response= "Hello!  Have a great night";
		
		return response;
	}

}
