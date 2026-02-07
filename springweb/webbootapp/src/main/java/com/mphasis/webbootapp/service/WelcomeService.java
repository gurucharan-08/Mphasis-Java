package com.mphasis.webbootapp.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {
	public List<String> greet(){
		return Arrays.asList("Welcome to SpringBoot!!","Happy Learning");
	
	}
}
