package com.ashu.socialmedia_Restapi.helloresources;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControler {

	@GetMapping("/hello-url")
	public String helloworld(){
		return "hello world there";
	}
}
