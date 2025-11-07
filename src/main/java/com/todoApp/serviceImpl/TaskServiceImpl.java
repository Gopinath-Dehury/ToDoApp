package com.todoApp.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.todoApp.DAO.TaskDAO;
import com.todoApp.model.Task;
import com.todoApp.service.TaskService;
@Component
public class TaskServiceImpl implements TaskService {

	@Autowired
	private TaskDAO taskDAO;

	@Override
	public Task save(Task task) {
		
		return taskDAO.save(task);
	}
	
	
	

}
