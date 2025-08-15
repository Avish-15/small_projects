package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.ToDo;

public interface service {

	public List<ToDo> getAllTasks();
	public void createTask(String title);
	public void deleteTask(Long id);
	public void toggleTask(Long id);
}
