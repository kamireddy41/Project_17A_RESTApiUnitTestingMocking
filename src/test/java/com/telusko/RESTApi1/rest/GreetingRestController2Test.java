package com.telusko.RESTApi1.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.telusko.RESTApi1.service.IGreetingService;

@WebMvcTest(GreetingRestController2.class)
public class GreetingRestController2Test 
{
	@MockBean
	private IGreetingService service;
	
	@Autowired
	private MockMvc mockMvc;
	
	
	@Test
	public void testGenerateGreetingsUnit() throws Exception
	{
		//Mocking
		Mockito.when(service.generateGreeting()).thenReturn("Good Evening");
		
		//RequestObject
		MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/greet");
		
		ResultActions result = mockMvc.perform(requestBuilder);
		
		MvcResult mvcResult = result.andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		int status=response.getStatus();
		
		//Unit testing // assertions
		assertEquals(200,status);
		
	}

}
