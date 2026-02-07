package com.mphasis.springaopapp.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(value = 1)
public class SecurityAspect {
	@Before("execution(* com.mphasis.springaopapp.service.*.*(..))")
	private void docheck() {
		System.out.println("checking security aspects...");

	}

}
