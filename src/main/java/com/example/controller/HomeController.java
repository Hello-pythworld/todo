package com.example.controller;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class HomeController {
	@GetMapping("/")
	public String home() {
		
		return "home";
	}
	
	@GetMapping("/todos/{id}/edit")
    public String editPage(@PathVariable("id") Long id, Model model) {
        model.addAttribute("todoId", id);
        return "edit";
    }
}
