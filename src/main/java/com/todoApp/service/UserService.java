package com.todoApp.service;

import org.springframework.stereotype.Service;

import com.todoApp.DTO.UserDTO;
import com.todoApp.model.Userr;

@Service
public interface UserService {
	
	public Userr registerUser(UserDTO userDTO);
//	public Userr getUserById(UserDTO userDTO);
	public Userr getUserById(String username);
	

}
