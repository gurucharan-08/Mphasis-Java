package com.mphasis.webbootapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.webbootapp.service.WelcomeService;
@RestController
public class WelcomeController {
	@Autowired
	private WelcomeService welcomeService;
	
	@GetMapping("/greet")
	public ResponseEntity<List<String>> greet(){
		return ResponseEntity.ok(welcomeService.greet());
	}

}
