package com.velammal.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class NavigationController {
	
	@RequestMapping(value = { "/login" })
	public String employee() {

		return "user/login";
	}
	
	@GetMapping("/bookDetails")
	public String hello(Model model) {
		model.addAttribute("message", "Hello from Controller!");
		return "user/book";  // /WEB-INF/view/user/book.jsp
	}

}
