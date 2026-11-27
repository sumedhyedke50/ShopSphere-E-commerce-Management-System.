package com.ShopSphere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	@GetMapping({"/","/home"})
	public String homePage() {
		return "home";
	}
	
	
	@GetMapping("/logout-success")
	public String logoutSuccess() {
	    return "logout";
	}

	@GetMapping("/products")
	public String product()
	{
		return "products";
	}
	
	@GetMapping("/categories")
	public String categories()
	{
		return "categories";
	}
	
}
