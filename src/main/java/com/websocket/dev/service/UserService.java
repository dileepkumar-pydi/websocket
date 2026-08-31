package com.websocket.dev.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

	public String getUser(int userId) {
		return "User " + userId + " found";
	}
}
