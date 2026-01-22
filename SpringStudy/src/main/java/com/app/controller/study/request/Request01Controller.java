package com.app.controller.study.request;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/*
 * 컴포넌트 등록 (컨트롤러)
 * 
 * 1. @Controller 어노테이션 추가
 * 2. servlet-context.xml 에 스캔 설정 범위안에 존재
 *		 base-package 패키지 하위 경로에 존재해야함
 *		 context:component-scan		base-package="com.app.controller"
 */
@Controller
public class Request01Controller {
	// return 해당 이름의 view 파일로 연결
	// viewResolver 설정
	/// WEB-INF/views/url1.jsp
	@RequestMapping("/url")
	public String url() {
		return "url1"; // view 파일명을 명시
	}

	@RequestMapping("/url2")
	public String url2() {
		return "home";
	}

	@RequestMapping("/url3")
	public String url3() {
		return "url3";
	}
	@RequestMapping("/url4")
	public String url4() {
		return "req/url4";
		// /WEB-INF/views/	.jsp
		// /WEB-INF/view/req/url4.jsp
	}
	
	// HTTP 통신 Method = GET POST DELETE PUT PATCH

		// GET(조회 read) POST (저장전달 Insert/Write)
		// 엽서(1장) 편지/소포
		// 주소+내용 주소 (내부 : 내용)

		// 크롬 브라우저 주소창 : http://localhost:8080/url4 -> 요청 (GET) 방식

		// GET POST 요청 Method 를 구분해서 요청처리

	@RequestMapping(value = "/url5", method = RequestMethod.GET)
	public String url5() {
		return "req/url4";
	}

	@RequestMapping(value = "/url6", method = RequestMethod.POST)
	public String url6() {
		return "req/url4";
	}

	@GetMapping("/url7")
	public String url7() {
		return "req/url4";
	}

//	포스트요청*******************
	@PostMapping("/url8")
	public String url8() {
		return "req/url4";
	}
	
	@GetMapping("/req/main")
	public String main() {
		return "req/main";
	}
}
