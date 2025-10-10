package com.mycompany.main.controller;

import org.springframework.web.bind.annotation.GetMapping;

@org.springframework.stereotype.Controller
public class Controller {

	@GetMapping("/home")
	public String openHomePage() {
		return "home";
	}
	
	@GetMapping("/login")
	public String openLoginPage() {
		return "index";
	}
	
}
