package com.springbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springbean.pojo.User;

@Component
public class UserService {
		
	@Autowired		// Dependency Injection
	private User user;
	
	//✔ @Autowired injects Student bean automatically
	//✔ No new keyword used → loose coupling
	
	
	
	public void userInfo() {
		System.out.println(user.getName());
		System.out.println(user.getAddress());
	}
}
