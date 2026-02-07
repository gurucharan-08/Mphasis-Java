package com.productmanagerapp.listener;

import java.net.http.WebSocket.Listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
@WebListener
public class UserSessionListener  implements HttpSessionListener{
	private static int active;
	
	@Override
	public void sessionCreated(HttpSessionEvent se) {
		active++;
		System.out.println("Session created..."+active);
	}
	
	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		active--;
		System.out.println("Session Destoryed..."+active);;
	}
	
	
	
	

}
