package com.akputtapaga.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WelcomeController {

	@GetMapping("/welcome")
	public ModelAndView getMessage() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg","Welome to Hyderabad");
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/greet")
	public ModelAndView greetMessage() {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "Good Morning");
		mav.setViewName("index");
		return mav;
	}
	
}
