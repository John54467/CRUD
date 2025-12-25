package com.crud.spring.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crud.spring.demo.Entity.UserEntity;
import com.crud.spring.demo.Repository.UserRepository;
import com.crud.spring.demo.exception.ResourceNotFoundexception;

@RestController
@RequestMapping("/api/users")
public class UserControllers {
	@Autowired
	private UserRepository userRepository;
	@GetMapping
	public List<UserEntity> getusers() {
		return userRepository.findAll();
	}
	
	@PostMapping
	public UserEntity createuser(@RequestBody UserEntity user){
		return userRepository.save(user);
		
	}
	
    @GetMapping("{id}")
	public UserEntity getUserById(@PathVariable Long id) {
		return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundexception("user not found given Id"+id));
	}
	
	@PutMapping("{id}")
	public UserEntity updateUser(@PathVariable Long id,@RequestBody UserEntity user) {
		UserEntity userDate=userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundexception("user not found given Id"+id));
		userDate.setEmail(user.getEmail());
		userDate.setName(user.getName());
		return userRepository.save(userDate);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<?> deleteUser(@PathVariable Long id) {
		UserEntity userDate=userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundexception("user not found given Id"+id));
		userRepository.delete(userDate);
		return ResponseEntity.ok().build();
		
	}

}
