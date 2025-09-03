package com.app.todoapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.todoapp.models.Task;

public interface TaskRepositiry extends JpaRepository<Task, Long> {
	

}
