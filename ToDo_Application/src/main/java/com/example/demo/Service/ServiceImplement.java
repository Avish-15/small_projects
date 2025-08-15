package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.ToDo;
import com.example.demo.Repository.Repository;

@Service
public class ServiceImplement implements service{

	@Autowired
	public Repository repo;

	@Override
	public List<ToDo> getAllTasks() {

		return repo.findAll();
	}

	@Override
	public void createTask(String title) {

		ToDo task=new ToDo();
		task.setTitle(title);
		task.setCompleted(false);
		 repo.save(task);
		 
		
	}

	@Override
	public void deleteTask(Long id) {

		repo.deleteById(id);
	}

	@Override
	public void toggleTask(Long id) {
	
		ToDo task =repo.findById(id)
		.orElseThrow(() ->new IllegalArgumentException("Invalid task id"));
		
		task.setCompleted(!task.isCompleted());
	    repo.save(task);
	}
	
	
		
	
}
