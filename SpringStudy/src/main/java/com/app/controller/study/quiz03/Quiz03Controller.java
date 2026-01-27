package com.app.controller.study.quiz03;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.app.dto.study.Product;
import com.app.dto.study.Quiz03;

@Controller
@RequestMapping("/quiz03")
public class Quiz03Controller {
	
	@GetMapping("/request1-1")
	public String param1(HttpServletRequest request) {
		//  localhost:8080/quiz03/request1-1?item=americano&type=coffee

		System.out.println("/quiz03/req1-1");
		System.out.println(request.getParameter("item"));
		System.out.println(request.getParameter("type"));

		return "quiz03/req1-1";
	}
	
	@GetMapping("/request1-2")
	public String param2(@RequestParam String item, @RequestParam String type) {
		//  localhost:8080/quiz03/request1-2?item=americano&type=coffee

		System.out.println("/quiz03/req1-2");
		System.out.println(item);
		System.out.println(type);

		return "quiz03/req1-1";
	}
	
	@GetMapping("/request1-3")
	public String param3(@RequestParam Map<String, String> paramMap) {
		// Map<키, 밸류>로 저장
		//  localhost:8080/quiz03/request1-3?item=americano&type=coffee

		System.out.println("/quiz03/req1-3");
		System.out.println(paramMap.get("item"));
		System.out.println(paramMap.get("type"));

		return "quiz03/req1-1";
	}
	
	@GetMapping("/request1-4")
	public String param4(@ModelAttribute Quiz03 quiz) {
		//  localhost:8080/quiz03/request1-4?item=americano&type=coffee

		System.out.println("/quiz03/req1-4");
		
		System.out.println(quiz);
		System.out.println(quiz.getItem());
		System.out.println(quiz.getType());

		return "quiz03/req1-1";
	}
	
	/***************************************************/
	/***************************************************/
	/***************************************************/
	
	@GetMapping("/viewData1-1")
	public String viewData1(HttpServletRequest request) {
		// localhost:8080/quiz03/viewData1-1?p1=abc

		System.out.println("/viewData1-1 요청");
		
		System.out.println(request.getParameter("p1"));

		// view에 데이터 전달
//		request.setAttribute(key, value);
		request.setAttribute("name", "아메리카노1"); // key, value
		request.setAttribute("type", "커피1"); // key, value

		return "quiz03/viewData1-1";
	}
	
	@GetMapping("/viewData1-2")
	public String viewData2(Model model) {
		// localhost:8080/quiz03/viewData1-2?p1=abc

		System.out.println("/viewData1-2 요청");
		model.addAttribute("name", "아메리카노2");
		model.addAttribute("type", "커피2");

		return "quiz03/viewData1-1";
	}
	
	@GetMapping("/viewData1-3")
	public ModelAndView viewData3(ModelAndView mav) {
		// localhost:8080/quiz03/viewData1-3?p1=abc

		mav.setViewName("quiz03/viewData1-1");

		mav.addObject("name", "아메리카노3");
		mav.addObject("type", "커피3");

		return mav;
	}
	
	@GetMapping("/viewData1-4")
	public String viewData4(Model model) {
		// localhost:8080/quiz03/viewData1-4

		System.out.println("/viewData1-4 요청");
		Quiz03 drinkItem = new Quiz03();
		drinkItem.setItem("아메리카노4");
		drinkItem.setType("커피4");
		model.addAttribute("drinkItem", drinkItem);
		//model에다 dringkItem 연결해주어야함

		return "quiz03/viewData1-4";
	}
	
}
