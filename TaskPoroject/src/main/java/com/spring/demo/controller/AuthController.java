package com.spring.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.demo.payload.UserDto;
import com.spring.demo.service.UsersService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private UsersService userService;

	
	//POST STORE THE USERS IN DB
	@PostMapping("/register")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
	{
     return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);	
	}
}
