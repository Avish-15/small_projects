package com.example.demo.Controller;

import org.hibernate.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Service.ServiceImplement;

@Controller
public class MyController {

	@Autowired
	public ServiceImplement serimp;
	
	@GetMapping("/")
	public String open(Model model){
		
		model.addAttribute("title",serimp.getAllTasks());
		return "todo";
	}
	
	@PostMapping
	public String addtask(@RequestParam("title")String title,Model model) {
		serimp.createTask(title);
		return "redirect:/";
	}
	
	@GetMapping("/{id}/delete")
	public String deletetask(@PathVariable Long id) {
		serimp.deleteTask(id);
		return "redirect:/";
	}
	
	@GetMapping("/{id}/toggle")
	public String toogletask(@PathVariable Long id) {
		serimp.toggleTask(id);
		return "redirect:/";
	}
}
