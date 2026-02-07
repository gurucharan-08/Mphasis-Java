package com.productmanagerapp.listener;

import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;
@WebListener
public class RequestAuditListener implements ServletRequestListener{
	
	@Override
	public void requestInitialized(ServletRequestEvent sre) {
		HttpServletRequest req= (HttpServletRequest)sre.getServletRequest();
		System.out.println("Req : "+req.getMethod()+ " : "+req.getRequestURI());
	}
	
	@Override
	public void requestDestroyed(ServletRequestEvent sre) {
		System.out.println("Processing completed for 1 thread..");
	
}
}
