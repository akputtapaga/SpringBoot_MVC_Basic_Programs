package com.akputtapaga.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DemoController {

	@GetMapping("/date")
	public ModelAndView myController() {
		ModelAndView mav = new ModelAndView();
		LocalDate todaysDate = LocalDate.now();
		mav.addObject("msg", "Todays Date is: "+todaysDate);
		mav.setViewName("index");
		return mav;
	}
}
