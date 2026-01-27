package com.app.controller.study.viewdata;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.app.dto.study.Product;

@Controller
public class ViewData01Controller {
	/*
	 * FE(사용자client) -> requesr(param) -> BE(Server) <--> DB(html/css/js)
	 * 
	 * (html/css/js) <--(jsp) <-- return view 자원[view에 필요한 데이터] <--
	 */

	@GetMapping("/viewData1")
	public String viewData1(HttpServletRequest request) {
		// HttpServletRequest HTTP 요청 전체를 담은 객체 (파라미터,헤더,쿠기,세션) 다있음
		// localhost:8080/viewData1?p1=abc

		System.out.println("/viewData1 요청");
		// 요청에 담긴 파라미터 확인
		System.out.println(request.getParameter("p1"));

		// view에 데이터 전달
//		request.setAttribute(key, value);
		request.setAttribute("store", "맘스터치"); // key, value
		request.setAttribute("menu", "싸이버거"); // key, value

		return "viewdata/viewData1";
	}

	@GetMapping("/viewData2")
	public String viewData2(Model model) {// jsp 데이터 전달 객체 Model(키-밸류)

		System.out.println("/viewData2 요청");
		model.addAttribute("store", "달식당");
		model.addAttribute("menu", "김치우동");

		return "viewdata/viewData1";
	}

	@GetMapping("/viewData3")
	public ModelAndView viewData3() {

		System.out.println("/viewData3 요청");

		ModelAndView mav = new ModelAndView();
		// ModelAndView (Model + View 를 한 번에 담는 객체)

		mav.setViewName("viewdata/viewData1");
		// setViewName 어떤 화면을 보여줄거야?

		mav.addObject("store", "김밥천국");
		mav.addObject("menu", "참치김밥");

		return mav;
	}

	@GetMapping("/viewData4")
	public ModelAndView viewData4(ModelAndView mav) {
		// ModelAndView를 매개로 미리 받음 (스프링이 알아서 만들어줌)

		System.out.println("/viewData4 요청");

		mav.setViewName("viewdata/viewData1");
		// setViewName 어떤 화면을 보여줄거야?

		mav.addObject("store", "전주해장");
		mav.addObject("menu", "콩나물비빔밥");

		return mav;
	}

	@GetMapping("/viewData5")
	public String viewData5(Model model) {

		System.out.println("/viewData5 요청");

		// 객체 전달
		Product product = new Product();
		product.setId("pdid");
		product.setName("nameprd");
		product.setPrice(123000);

		model.addAttribute("product", product);

		model.addAttribute("store", "달식당");
		model.addAttribute("menu", "김치우동");

		return "viewdata/viewData5";
	}

	// HttpServletRequest 매개변수 request.setAttribute 써야함
	@GetMapping("/viewData6")
	public String viewData6(HttpServletRequest request) {

		System.out.println("/viewData6 요청");
		// 프로그램
		// 매개변수 -> 로직 -> 리턴(반환) 방식이 대부분

		// localhost:8080/viewData6?search=커피

		// 요청 들어온 파라미터
		String search = request.getParameter("search");

		// view Data 전달
		// request.setAttribute("","");

		request.setAttribute("store", "오늘의 카페");
		request.setAttribute("menu", "음료다수~");

		if (search.equals("커피")) {
			Product p = new Product();
			p.setId("coffee");
			p.setName("아메리카노");
			p.setPrice(5000);

			request.setAttribute("product", p);
		} else {
			Product p = new Product();
			p.setId("rea");
			p.setName("밀크티");
			p.setPrice(6000);

			request.setAttribute("product", p);
		}

		return "viewdata/viewData5";
	}

	// Model 식 model.addAttribute 써야함
	@GetMapping("/viewData7")
	public String viewData7(@RequestParam(required = false) String search, Model model) {

		System.out.println("/viewData7 요청");

		model.addAttribute("store", "오늘의 카페");
		model.addAttribute("menu", "음료다수~");

		if (search != null) {
			if (search.equals("커피")) {
				Product p = new Product();
				p.setId("coffee");
				p.setName("아메리카노");
				p.setPrice(5000);

				model.addAttribute("product", p);
			} else {
				Product p = new Product();
				p.setId("rea");
				p.setName("밀크티");
				p.setPrice(6000);

				model.addAttribute("product", p);
			}
			return "viewdata/viewData5";
		}
		return "viewdata/viewData5";
	}

}
