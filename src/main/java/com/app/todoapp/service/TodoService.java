package com.app.todoapp.service;

import java.util.List;
import com.app.todoapp.repository.TaskRepositiry;
import org.springframework.stereotype.Service;

import com.app.todoapp.models.Task;

@Service
public class TodoService {

    private final TaskRepositiry taskRepositiry;
	
	private TodoService(TaskRepositiry taskRepositiry) {
		
		this.taskRepositiry = taskRepositiry;
	}

	public List<Task> getAllTasks() {
		return taskRepositiry.findAll();
	}

	public void createTask(String title) {
		Task task=new Task();
		task.setTitle(title);
		task.setCompleted(false);
		taskRepositiry.save(task);
	}
	
	public void deleteTask(Long id) {
		taskRepositiry.deleteById(id);
	}

	public void toggleTask(Long id) {
		Task task=taskRepositiry.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid task id"));
		task.setCompleted(!task.isCompleted());
		taskRepositiry.save(task);
	}

}
