package com.mphasis.springaopapp.aspect;

import java.time.LocalDateTime;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;


@Aspect
@Component
@Order(value = 2)
public class LogAspect {
	
	//@Before("execution(* com.mphasis.springaopapp.service.*.*(..))")
	public void logBefore() {
		System.out.println("Log before....."+LocalDateTime.now());
	}
	//@After("execution(* com.mphasis.springaopapp.service.*.*(..))")
	public void logAfter() {
		System.out.println("Log After....."+LocalDateTime.now());
	}
	
	@Around("execution(* com.mphasis.springaopapp.service.*.*(..))")
	public void BeforAndAfter(ProceedingJoinPoint pj) {
		logBefore();
		try {
			pj.proceed();  //go and execute the actual method and return back to the next function
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logAfter();
		

	}


}
