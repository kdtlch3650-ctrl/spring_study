package com.app.controller.study.viewdata;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewData01Controller {

	
	@GetMapping("/viewData1")
	public String viewData1(HttpServletRequest request) {
		
		// localhost:8080/viewData1?p1=abc
		
		System.out.println("/viewData1 요청");
		//요청에 담긴 파라미터 확인
		System.out.println(request.getParameter("p1"));
		
		//view에 데이터 전달
//		request.setAttribute(key, value);
		request.setAttribute("store", "맘스터치"); // key, value
		request.setAttribute("menu", "싸이버거"); // key, value
		
		return "viewdata/viewData1";
		
	}
}
