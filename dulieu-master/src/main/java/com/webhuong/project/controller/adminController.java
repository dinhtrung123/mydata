package com.webhuong.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import com.webhuong.project.util.MessageUtil;

@Controller
@RequestMapping("/admin/")
public class adminController {
	@Autowired
	private MessageUtil messageUtil;

	@RequestMapping(value = "/decoratorsadmin", method = RequestMethod.GET)
	public ModelAndView admin() {
		ModelAndView mav = new ModelAndView("decorators/admin/admin");
		return mav;
	}

	@RequestMapping(value = "/quanliadmin", method = RequestMethod.GET)
	public ModelAndView homeAdmin() {
		ModelAndView mav = new ModelAndView("views/admin/home");
		return mav;
	}

	@RequestMapping(value = "/quanly", method = RequestMethod.GET)
	public ModelAndView quanLy(@RequestParam(value = "id", required = false) Long id) {
		ModelAndView mav = new ModelAndView("views/abc");

		return mav;
	}

	@RequestMapping(value = "/ghiphatgoc", method = RequestMethod.GET)
	public ModelAndView ghiPhatGoc(@RequestParam(value = "id", required = false) Long id) {
		ModelAndView mav = new ModelAndView("phantichphatgoc/ghiPhatGoc");
		return mav;
	}

	@RequestMapping(value = "/biphatgoc", method = RequestMethod.GET)
	public ModelAndView biPhatGoc(@RequestParam(value = "id", required = false) Long id) {
		ModelAndView mav = new ModelAndView("phantichphatgoc/biPhatGoc");
		return mav;
	}
	
	@RequestMapping(value = "/phantichtrandau", method = RequestMethod.GET)
	public ModelAndView ghiBanThang(@RequestParam(value = "id", required = false) Long id) {
		ModelAndView mav = new ModelAndView("phantichtrandau/phantichtrandau");
		return mav;
	}
	
	
	
	
}
