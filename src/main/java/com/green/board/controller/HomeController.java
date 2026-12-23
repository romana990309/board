package com.green.board.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
	
	@RequestMapping("/")
	public String home() {
		return "home";
	}
	
	//http://localhost:8080/test
	@RequestMapping("/test")
	@ResponseBody
	public String test() {
		return "<h2>hello</h2>";
	}
	
}
