package com.akputtapaga.ReqParamController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class RequestParamController {
	
	@GetMapping("/welcome")
	public ModelAndView getWelcomeMsg(@RequestParam String name) {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg","Welcome "+name+" Glad to meet you");
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/trainer")
	public ModelAndView smbsTrainer(@RequestParam String name, @RequestParam String course) {
		ModelAndView mav = new ModelAndView();
		mav.addObject("msg", name+ " is good at teaching "+course);
		mav.setViewName("index");
		return mav;
	}
	
}
