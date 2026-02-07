package com.myweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class GreetController {
	@RequestMapping(value ="/greet" ,method = RequestMethod.GET)
	public String greet() {
		return "greetpage";
	}
	
	@GetMapping("/mphasis")
	public String mphasis() {
		return "mphasispage";
	}
	
	@GetMapping("/login")
	public String login() {
		return "loginpage";
	}
	
	@GetMapping("/add")
	public String addc() {
		return "contactadd";
	}
	
	@PostMapping("/dologin")
	public String dologin(@RequestParam("lg") String login , @RequestParam("pw") String password , Model model) {
		if(login.equals("tom") && password.equals("123")) {
			model.addAttribute("user", login);
			return "welcomepage";}
			else {
			model.addAttribute("user","Invalid");
			return "loginpage";
	}}

}
