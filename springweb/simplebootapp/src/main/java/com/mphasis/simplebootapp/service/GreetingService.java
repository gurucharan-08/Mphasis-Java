package com.mphasis.simplebootapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {
	
		@Value("${message} ")//Value these are defined application 
		private String message;
		@Value("${location}")
		private String location;
		
		private Logger logger = LoggerFactory.getLogger(getClass());
		
		public String greet() {
		logger.info("executing greet()");
		logger.info(message+","+location);
		logger.error("Why did you make this error,  You are Unfit for this job, Go Die##");
		return message + "," + location;

}
}
