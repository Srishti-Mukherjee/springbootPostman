package com.example.demo;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExitController {

	private final ConfigurableApplicationContext context;

	public ExitController(ConfigurableApplicationContext context) {
		this.context = context;
	}

	@GetMapping("/exit")
	public String exitApp() {

	    new Thread(() -> {
	        try {
	            Thread.sleep(1000); // wait 1 second
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	        context.close();
	    }).start();

	    return "Application is shutting down...";
	}
}