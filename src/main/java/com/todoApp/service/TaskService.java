package com.todoApp.service;

import org.springframework.stereotype.Service;

import com.todoApp.model.Task;
import com.todoApp.model.Userr;

@Service
public interface TaskService {

	public Task save(Task task);


}
