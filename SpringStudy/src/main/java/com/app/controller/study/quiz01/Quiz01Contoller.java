package com.app.controller.study.quiz01;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/quiz01")
public class Quiz01Contoller {
	
	@RequestMapping("/main") // 어떤 주소로 접속 했을때!
	public String main() { // 이 메소드를 실행
		// return -> view 자원이름

		return "quiz01/main";
	}
	@RequestMapping("/product/mouse") // 어떤 주소로 접속 했을때!
	public String mouse() { // 이 메소드를 실행
		// return -> view 자원이름

		return "quiz01/product/mouse";
	}
	@RequestMapping("/product/keyboard") // 어떤 주소로 접속 했을때!
	public String keyboard() { // 이 메소드를 실행
		// return -> view 자원이름

		return "quiz01/product/keyboard";
	}
}
