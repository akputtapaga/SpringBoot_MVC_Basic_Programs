package com.akputtapaga.PathController;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class PathParameters {

	@GetMapping("/pathParam/{name}/{age}")
	public ModelAndView pathParams(@PathVariable String name, @PathVariable Integer age){
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", "I am "+name+" and i am "+age+" years old");
		mav.setViewName("index");
		return mav;
	}
	
	// Simple and easy, here the return type is String 
	
	@GetMapping("/greetMsg/{name}")
	public String greetMessage(@PathVariable String name, Model model) {
		model.addAttribute("msg","Good Morning "+name+" Sir");
		return "index";
	}
	
	
	
}
