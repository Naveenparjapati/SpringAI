package com.Naveen97.SpringAI1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenAiController {

	ChatService chatService;
	
	
	
	public GenAiController(ChatService chatService) {
		this.chatService=chatService;
	}

	@GetMapping("/askai")
	public String getResponce(@RequestParam  String prompt)
	{
		return chatService.getResponce(prompt);
	}
	
	@GetMapping("/ask")
	public String getResponse(@RequestParam String prompt) {
	    try {
	        return chatService.getResponce(prompt);
	    } catch (Exception ex) {
	        return "Error: " + ex.getMessage();
	    }
	}

	
}
