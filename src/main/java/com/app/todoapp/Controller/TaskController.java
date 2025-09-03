package com.app.todoapp.Controller;


import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.todoapp.models.Task;
import com.app.todoapp.service.TodoService;

@Controller
//@RequestMapping("/task")
public class TaskController {
	
	private final TodoService todoService;
	
	public TaskController(TodoService todoService) {
		this.todoService=todoService;
	}

	@GetMapping
	public String getTask(Model model) {
		List<Task> task=todoService.getAllTasks();
		model.addAttribute("task",task);
		return "task";
	}
	
	@PostMapping
	public String createTask(@RequestParam String title) {
		todoService.createTask(title);
		return "redirect:/";
	}
	
	@GetMapping("/{id}/delete")
	public String deleteTask(@PathVariable Long id) {
		todoService.deleteTask(id);
		return "redirect:/";
	}
	
	@GetMapping("/{id}/toggle")
	public String toggleTask(@PathVariable Long id) {
		todoService.toggleTask(id);
		return "redirect:/";
	}
	
}
