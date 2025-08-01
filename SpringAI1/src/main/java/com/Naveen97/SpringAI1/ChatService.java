package com.Naveen97.SpringAI1;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ChatService {
    
	
	private final ChatModel chatModel;
	
	public ChatService(ChatModel chatModel) {
		// TODO Auto-generated constructor stub
		this.chatModel=chatModel;
	}
	
	public String getResponce(String prompt)
	{
		return chatModel.call(prompt);
		
	}
	
	
}
