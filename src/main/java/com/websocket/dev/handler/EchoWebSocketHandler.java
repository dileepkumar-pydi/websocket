package com.websocket.dev.handler;

import com.websocket.dev.service.UserService;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class EchoWebSocketHandler extends TextWebSocketHandler {

	private final UserService userService;

	public EchoWebSocketHandler(UserService userService) {
		this.userService = userService;
	}

	@Override
	protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
		System.out.println("Received: " + message.getPayload());
		String response = userService.getUser(101);
		session.sendMessage(new TextMessage(response));
	}
}
