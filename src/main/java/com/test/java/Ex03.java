package com.test.java;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.test.java.model.CrawlDAO;
import com.test.java.model.MovieDTO;

@WebServlet(value = "/ex03.do")
public class Ex03 extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//Ex03.java
		// 무비차트 -> 크롤링 
		//	-> 영화 20개 정보(영화명, 개봉일, 감독, 배우, 포스터)
		
		//컨트롤러(서블릿)
		// - 하위 객체 -> 업무들을 각각 위임
		CrawlDAO dao = new CrawlDAO();
		
		//Jsoup만이 사용하는 형태로 결과를 받아오지 말 것
		List<MovieDTO> list = dao.list();
		
		req.setAttribute("list", list);
		
		RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/ex03.jsp");
		dispatcher.forward(req, resp);
	}
}