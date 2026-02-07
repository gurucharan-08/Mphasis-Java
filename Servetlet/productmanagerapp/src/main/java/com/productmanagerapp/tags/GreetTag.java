package com.productmanagerapp.tags;

import java.io.IOException;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

public class GreetTag extends SimpleTagSupport {
private String name;
private String email;

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}
@Override
public void doTag() throws JspException, IOException {
	JspWriter out=getJspContext().getOut();
	out.println("Hello, "+(name  != null ? name: "Guest")+"!\n");
	out.println("\nEmail: "+(email  != null ? email: "")+"@gmail.com");
}


}
