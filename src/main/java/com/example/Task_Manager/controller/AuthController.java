package com.example.Task_Manager.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_Manager.TokenUtil;
import com.example.Task_Manager.model.Task;
import com.example.Task_Manager.model.User;
import com.example.Task_Manager.repository.TaskRepository;
import com.example.Task_Manager.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserRepository repo;
	
	@Autowired
	private TokenUtil tokenUtil;
	
	@Autowired
	private TaskRepository noteRepo;
	
	@PostMapping("/register")
	public String register(@RequestBody User user) {
		repo.save(user);
		return "Registered";
	}
	
	@PostMapping("/login")
	public String login(@RequestBody User user) {
		
		User dbUser=repo.findByUsername(user.getUsername());
		if(dbUser!=null && dbUser.getPassword().equals(user.getPassword())) {
			return tokenUtil.generateToken(user.getUsername());
		}
		
		return "Invalid";
	}
	
	@DeleteMapping("/{username}")
	public String deleteUser (@PathVariable String username) {
		User User=repo.findByUsername(username);
		if(User!=null) {
			return "User not found";
		}
		noteRepo.deleteAll(noteRepo.findByUsername(username));
		repo.delete(User);
		
		return "User and task deleted";
	}
	
	
	
	
	
	
	
	
}
