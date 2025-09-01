package com.webhuong.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/vidu/")
public class vidu {
	 @RequestMapping(value = "/giohang", method = RequestMethod.GET)
	    public ModelAndView abc(@RequestParam(value = "id" , required = false) Long id) {
	        ModelAndView mav = new ModelAndView("giohang/gio-hang");
	        
	       
	      
	        
	        return mav;
	    }
}
