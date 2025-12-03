package com.telusko.RESTApi1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.RESTApi1.service.IGreetingService;

@RestController
public class GreetingRestController2 
{
	@Autowired
	private IGreetingService service;
	
	@GetMapping("/greet")
	public ResponseEntity<String> generateGreetings()
	{
		String response=service.generateGreeting();
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}
	
}
