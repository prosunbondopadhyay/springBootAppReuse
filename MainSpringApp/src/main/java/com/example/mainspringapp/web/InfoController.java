package com.example.mainspringapp.web;

import com.example.reuse.liba.service.GreetingService;
import com.example.reuse.libb.service.EnvironmentDetails;
import com.example.reuse.libb.service.EnvironmentInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class InfoController {

    private final GreetingService greetingService;
    private final EnvironmentInfoService environmentInfoService;

    public InfoController(GreetingService greetingService,
                          EnvironmentInfoService environmentInfoService) {
        this.greetingService = greetingService;
        this.environmentInfoService = environmentInfoService;
    }

    @GetMapping
    public InfoResponse info(@RequestParam(defaultValue = "Developer") String name) {
        String greeting = greetingService.buildGreeting(name);
        EnvironmentDetails environmentDetails = environmentInfoService.currentDetails();
        return new InfoResponse(greeting, environmentDetails);
    }
}
