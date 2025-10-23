package com.AutoDeploy.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autodeploy")

public class AutoDeployController {
	
	@GetMapping("/get")
	public String display() {
		return "Hii there";
	}
	
	@GetMapping("/getting/{a}")
	public String displayName(@PathVariable String a) {
		return "Hello "+a;
	}

}
