package com.spring.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.demo.payload.JWTAuthResponse;
import com.spring.demo.payload.LoginDto;
import com.spring.demo.payload.UserDto;
import com.spring.demo.security.JwtTokenProvider;
import com.spring.demo.service.UsersService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
	private UsersService userService;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtTokenProvider jwtTokenProvider;

	
	//POST STORE THE USERS IN DB
	@PostMapping("/register")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto)
	{
     return new ResponseEntity<>(userService.createUser(userDto), HttpStatus.CREATED);	
	}
	
	@PostMapping("/login")
	public ResponseEntity<JWTAuthResponse> loginUser(@RequestBody LoginDto loginDto)
	{
		Authentication authentication = authenticationManager.authenticate(
				
				new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
				
				);
	
		System.out.println(authentication);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		
		String token = jwtTokenProvider.generateToken(authentication);
				
		return ResponseEntity.ok(new JWTAuthResponse(token));
		
	}
	
	
}
