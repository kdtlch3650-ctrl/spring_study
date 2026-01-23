package com.app.controller.study.quiz02;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/quiz02")
public class Quiz02Contoller {
	
	@GetMapping("/req1") 
	public String req1() { 
		
		System.out.println("/quiz02/req1 GET 요청");
		return "quiz02/req1";
	}
	@PostMapping("/req2") 
	public String req2() { 
		
		System.out.println("/quiz02/req2 POST 요청");
		return "quiz02/req2";
	}
	@RequestMapping("/req3") 
	public String req3(@RequestParam String data1, @RequestParam(required = false, defaultValue = "값이 없어요") String data2) { 
		
		System.out.println("/quiz02/req3 요청");
		System.out.println(data1);
		System.out.println(data2);
		return "quiz02/req3";
	}
}
