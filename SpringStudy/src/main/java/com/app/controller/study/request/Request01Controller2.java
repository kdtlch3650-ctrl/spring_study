package com.app.controller.study.request;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/*
 * 
@Controller
public class Request01Controller2 {
	
	@RequestMapping("/request02/url02")
	public String url02() {
		return "url1";
	}
	@RequestMapping("/request02/url03")
	public String url03() {
		return "url1";
	}
	@RequestMapping("/request02/url04")
	public String url04() {
		return "url1";
	}
}
*****************반복된 /request02 베이스 경로
*/
//공통된 부분 맨위에 올려 반복제거 가능
@Controller
@RequestMapping("/request02")
public class Request01Controller2 {

	// @RequestMapping("/request02/url02")
	@RequestMapping("/url02")
	public String url02() {
		return "url1";
	}

	// @RequestMapping("/request02/url03")
	@RequestMapping("/url03")
	public String url03() {
		return "url1";
	}

	// @RequestMapping("/request02/url04")
	@RequestMapping("/url04")
	public String url04() {
		return "req/url1";
	}

	

}