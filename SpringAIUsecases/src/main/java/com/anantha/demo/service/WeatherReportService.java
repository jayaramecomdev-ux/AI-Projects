package com.anantha.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WeatherReportService {

private final ChatClient chatClient;

	public WeatherReportService(ChatClient.Builder chatClientBuilder) {
		this.chatClient = chatClientBuilder.build();
	}

    public String getWeatherReport(String city) {
        String prompt = "Tell me about weather report in city" + city;
        return chatClient.prompt().user(prompt).call().content();
    }
}
