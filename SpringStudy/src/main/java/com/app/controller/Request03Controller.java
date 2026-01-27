package com.app.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.app.controller.study.quiz01.Quiz01Contoller;
import com.app.dto.study.ProductRequestForm;

@Controller
@RequestMapping("/request03")
public class Request03Controller {

    private final Quiz01Contoller quiz01Contoller;

    Request03Controller(Quiz01Contoller quiz01Contoller) {
        this.quiz01Contoller = quiz01Contoller;
    }

	@GetMapping("/param1")
	public String param1(HttpServletRequest request) {
		//HttpServletRequest HTTP 요청 전체를 담은 객체 (파라미터,헤더,쿠기,세션) 다있음
		// localhost:8080/request03/param1?msg=hi&page=1&level=5

		System.out.println("/request03/param1");
		System.out.println(request.getParameter("msg"));
		System.out.println(request.getParameter("page"));
		System.out.println(request.getParameter("level"));

		return "req/param/param1";
	}

	@PostMapping("/param2")
	public String param2(HttpServletRequest request) {
		// localhost:8080/request03/param2?name=abc&count=123

		System.out.println("/request03/param2");
		System.out.println(request.getParameter("name"));
		System.out.println(request.getParameter("count"));

		return "req/param/param2";

	}

	@GetMapping("/param3")
	public String param3(HttpServletRequest request) {
		// localhost:8080/request03/param3?p1=10&p2=20&p3=30

		System.out.println("/request03/param3");
		System.out.println(request.getParameter("p1"));
		System.out.println(request.getParameter("p2"));
		System.out.println(request.getParameter("p3"));
		// 단일 파라미터 값 가져옴

		// 여러개 복수개 파라미터 값
		String[] p3values = request.getParameterValues("p3");
		for (String s : p3values) {
			System.out.println(s);
		}

		return "req/param/param2";
	}

//	매개변수 받아 사용하기
	@RequestMapping("/param4")
	public String param4(@RequestParam String p1, @RequestParam String p2) {
		// @RequestParam request로 받은것 중 string p1 
		// String item = request.getParameter("item"); 이것의 매개변수화
		// p1을 String 타입으로 해주는 효과도 있음
	
		// localhost:8080/request03/param4?p1=10&p2=20
		System.out.println("/request03/param4");
		System.out.println(p1);
		System.out.println(p2);

		return "req/param/param2";
	}

//	required 기본 조건 / 필수 인가?에 대한 조건
	@RequestMapping("/param5") // required = false 생략가능
	public String param5(@RequestParam String p1, @RequestParam(required = false) String p2) {
		// localhost:8080/request03/param5?p1=10&p2=20
		// localhost:8080/request03/param5?p1=10

		System.out.println("/request03/param5");
		System.out.println(p1);
		System.out.println(p2);

		return "req/param/param2";
	}

//	required 기본 조건 기본값(defaultValue) / 필수 인가?에 대한 조건
	@RequestMapping("/param6") // required = false 생략가능
	public String param6(@RequestParam String p1,
			@RequestParam(required = false, defaultValue = "p2Default") String p2) {
		// localhost:8080/request03/param6?p1=10
		
		System.out.println("/request03/param5");
		System.out.println(p1);
		System.out.println(p2);

		return "req/param/param2";
	}
	
//	Map 방식으로 키밸류를 자유로운 갯수 받아 사용
	@RequestMapping("/param7")
	public String param7(@RequestParam Map<String, String> paramMap) {
			// localhost:8080/request03/param7?p1=10&p2=50&count=99
		System.out.println("/request03/param7");
		System.out.println(paramMap.get("p1"));
		System.out.println(paramMap.get("p2"));
		System.out.println(paramMap.get("count"));

		return "req/param/param2";
	}
	
//	Get,post 같이 쓰기 값 받고 값 주고
//	Get으로 로그인 페이지 요구 -> ID,PS 등 입력 한걸 보냄 (Post)
	@GetMapping("/param8") //GET 요청 파라미터에 따라서 화면 연결
	public String param8() {
		System.out.println("/request03/param8 [GET 요청]");
		
		return "req/param/param8";
	}
	
	@PostMapping("/param8") //POST 쓰기/저장 데이터 전달 -> 실제 데이터 받고 로직 처리
	//이름 후보
	//param8Action
	//param8process
	public String param8(@ModelAttribute ProductRequestForm product) { //dto 객체
		// 								ProductRequestForm(type 포함됨) type이 없어도 사용 가능 
		System.out.println("/request03/param8 [POST 요청]");
		
		//처리하는 로직
		System.out.println(product);
		
		return "req/param/param8after";
		
	}
	
	//localhost:8080/request03/param9?itemId=123 X
	//localhost:8080/request03/param9/123 O
	@RequestMapping("/param9/{itemId}")
	public String param9(@PathVariable String itemId) {
		System.out.println("/request03/param9/{itemId}");
		System.out.println(itemId);
		
		return "req/param/param2";
	}
	
}
