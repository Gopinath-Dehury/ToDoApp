package com.todoApp.serviceImpl;

import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.todoApp.DAO.UserDAO;
import com.todoApp.DTO.UserDTO;
import com.todoApp.model.Userr;
import com.todoApp.service.UserService;
@Component
public class UserServiceImpl implements UserService{

	
	@Autowired
	UserDAO userDAO;

	@Override
	public Userr registerUser(UserDTO userDTO) {
	    // 1. Manually create the entity and map the fields you need.
	    Userr user = new Userr();
	    user.setUsername(userDTO.getUsername());
	    user.setPassword(userDTO.getPassword());

	    // 2. Save the entity to the database.
	    Userr savedUser = userDAO.save(user);

	    // 3. Return the response with the created entity.
	    return savedUser;
	}

//	@Override
//	public Userr getUserById(UserDTO userDTO) {
//		if(userDAO.findById(userDTO.getUsername())!=null) {
//			return userDAO.findById(userDTO.getUsername()).orElseThrow(()->{throw new NoSuchElementException();});
//		}
//		return null;
//	}

	@Override
	public Userr getUserById(String username) {
//	  Userr user = userDAO.findById(username).orElseThrow(()->{throw new NoSuchElementException();});
		
		return userDAO.findById(username).orElseThrow(()->{throw new NoSuchElementException();});
			
	}
}
