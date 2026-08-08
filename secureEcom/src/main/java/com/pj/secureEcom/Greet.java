package com.pj.secureEcom;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class Greet {
	
	@RequestMapping("/")
	public String greeting(HttpServletRequest request ) {
		return "hi pramod" + request.getSession().getId();
	}
}
