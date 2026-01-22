package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller //붙어있어야 사용가능
public class HomeController {

	@RequestMapping("/") //이 경로로 접속 했을 때 이 메서드 실행됨
	public String home() {

//return "/WEB-INF/views/home.jsp";
//return "/WEB-INF/views/mainpage.jsp";

//--ViewResolver 설정 이후
		return "home"; 
		//return "/WEB-INF/views/home.jsp";이지만 ViewResolver로 축약
		//servlet-context에 있음
		//String 문자를 리턴 하는게 아니라
		//View 자원 이름을 리턴하는 것
	}
}