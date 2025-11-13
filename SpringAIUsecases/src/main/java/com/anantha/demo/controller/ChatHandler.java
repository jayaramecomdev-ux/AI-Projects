package com.anantha.demo.controller;

import com.anantha.demo.service.WeatherReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatHandler {
    @Autowired
    private WeatherReportService weatherReportService;

    @GetMapping("/weather")
    public String getWeather(@RequestBody String message) {
       return weatherReportService.getWeatherReport(message);
    }
}
