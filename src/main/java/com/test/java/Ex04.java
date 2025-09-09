package com.test.java;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(value = "/ex04.do")
public class Ex04 extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//Ex04.java
		//db작업 -> 주소록 select했다고 가정
		List<HashMap<String, String>> list = new ArrayList<HashMap<String,String>>();
		
		HashMap<String, String> m1 = new HashMap<String, String>();
		m1.put("name", "참새");
		m1.put("address", "서울시");
		list.add(m1);
		
		HashMap<String, String> m2 = new HashMap<String, String>();
		m2.put("name", "까치");
		m2.put("address", "부산");
		list.add(m2);
		
		HashMap<String, String> m3 = new HashMap<String, String>();
		m3.put("name", "독수리");
		m3.put("address", "대구");
		list.add(m3);
		
		HashMap<String, String> m4 = new HashMap<String, String>();
		m4.put("name", "앵무새");
		m4.put("address", "울산");
		list.add(m4);
		
		HashMap<String, String> m5 = new HashMap<String, String>();
		m5.put("name", "비둘기");
		m5.put("address", "광주");
		list.add(m5);
		
		req.setAttribute("list", list); //list를 jsp로 전달
		
		RequestDispatcher dispatcher = req.getRequestDispatcher("/WEB-INF/views/ex04.jsp");
		dispatcher.forward(req, resp);
	}
}