package com.myweb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.myweb.model.Contact;
import com.myweb.service.ContactService;

@Controller
public class ContactController {
	@Autowired
	private ContactService contactService;
	
	
	
	
	@GetMapping("/contactlist")
	public String getContacts(Model model) {
		model.addAttribute("contacts", contactService.getAll());
		return "contactlistpage";
	}
	

@GetMapping("/contacts")
    public String addContact() {
	return "contactadd";
}

@PostMapping("/doadd")
public String doAdd(@ModelAttribute Contact contact, Model model) {
    contactService.save(contact);
    model.addAttribute("contacts", contactService.getAll());
    return "contactlistpage";
}


}
