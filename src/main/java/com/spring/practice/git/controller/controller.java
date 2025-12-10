package com.spring.practice.git.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {
	
	
	//in browser when we type http://localhost:portnum/endpoint
	//(here it is http://localhost:41407/welcome then it will prints Welcome to RESTAPI Spring application without spring security 
	
	
	@GetMapping("/hi")
	public String sayWelcome() {
		return "Welcome to basic spring application";
	}

}