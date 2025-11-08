 package com.todoApp.controller;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.todoApp.DAO.TaskDAO;
import com.todoApp.DTO.TaskDTO;
import com.todoApp.DTO.UserDTO;
import com.todoApp.model.Task;
import com.todoApp.model.Userr;
import com.todoApp.service.TaskService;
import com.todoApp.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/todoapp")
public class UserController {

	
	@Autowired
	private UserService userService;
	
	@Autowired
	private TaskService taskService;
	
	@Autowired
	private TaskDAO dao;
	
	//hello to build jenkins project
	//SHOW REGISTRATION FORM 
	@GetMapping("/registerform")
	public String showRegisterform(Model model) {
		model.addAttribute("user",new UserDTO());
		return "register";
		
	}
	
	//SAVE USER
	@PostMapping("/register")
	public String RegisterUser(Model model,UserDTO userDTO) {
			System.out.println("hiiiiiiiii");
		model.addAttribute("user",new UserDTO());
		Userr registerUser = userService.registerUser(userDTO);
//		registerUser=null;//for testing purpose only
		if(registerUser!=null) {
			return "login";
		}else {
			model.addAttribute("msg","Registration Unsuccesful");
			return "register";
		}
	}
	
	//LOGIN AUTHENTICATION AND VERIFICATION AND ADDING SESSION
	@PostMapping("/login")
	public String userhome(Model model,UserDTO userDTO,HttpSession httpSession)
	{
//		System.out.println(userDTO.getPassword()==userService.getUserById(userDTO).getPassword());
//		System.out.println(userDTO.getPassword().length()+"      "+userService.getUserById(userDTO).getPassword().length());
		
		
		if(userDTO.getPassword().equalsIgnoreCase(userService.getUserById(userDTO.getUsername()).getPassword())){
			httpSession.setAttribute("username",userDTO.getUsername() );
			httpSession.setAttribute("password", userDTO.getPassword());

			return "home";
		}
		model.addAttribute("user",new UserDTO());
		model.addAttribute("msg","Login Unsuccesful");
		return "login";
	}
	
	
	
	@GetMapping("/show-create-task-form")
	public String taskform(Model model)
	{
		System.out.println("hiiiii");
		model.addAttribute("task",new TaskDTO());
		return "newtask";
	}
	
	
	@PostMapping("save-task")
	public String savetask(Model model,TaskDTO taskDTO,HttpSession httpSession)
	{
		System.out.println("saving new task");
		String username=(String)httpSession.getAttribute("username");
		System.out.println(username);
		
		Userr user = userService.getUserById(username);// this is entity object
		
		Task task=new Task();
		task.setUser(user);
		task.setName(taskDTO.getName());
		task.setDuration(taskDTO.getDuration());
//		BeanUtils.copyProperties(taskDTO, task);
		Task savedTask=taskService.save(task);
		System.out.println("hiiiii");
		if(savedTask!=null) {
			model.addAttribute("msg","New Task Added Successfully.");
			return "home";
		}else {
			model.addAttribute("msg"," Unsuccesful");
			return "newtask";

		}
	}
	
	
	
	@GetMapping("/show-tasks")
	public String showTask(HttpSession httpSession,Model model) {
		
		String username=(String)httpSession.getAttribute("username");
		Userr user = userService.getUserById(username);
		List<Task> listtask = dao.findAllByUser(user);
		model.addAttribute("tasks",listtask);
		
		
		
		return "viewtasks";
		
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession httpSession,Model model) {
		httpSession.invalidate();
		model.addAttribute("msg","logout sucessfully");
		model.addAttribute("user",new UserDTO());
		return "login";
	}
	
	@GetMapping("/loginform")
	public String loginform(Model model)
	{
		System.out.println("redirecting login from register page ");
		model.addAttribute("user",new UserDTO());
		return "login";
	}
	
	
	
	
	
	

}
