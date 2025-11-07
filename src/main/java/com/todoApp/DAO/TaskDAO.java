package com.todoApp.DAO;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todoApp.model.Task;
import com.todoApp.model.Userr;

public interface TaskDAO extends JpaRepository<Task, String> {

	
	List<Task> findAllByUser(Userr user);


}
