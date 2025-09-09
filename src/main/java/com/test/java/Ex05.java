package com.test.java;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class Ex05 {

	public static void main(String[] args) {
		try {
			String url = "http://localhost:8080/crawl/ex04.do";
			
			Document doc = Jsoup.connect(url).get();
			
			//목록1 #list1 - 정적컨텐츠
			System.out.println(doc.select("#list1"));
			System.out.println();
			
			//목록2 #list2 - 동적컨텐츠(CSR)
			System.out.println(doc.select("#list2"));
			System.out.println();
			
			//목록3 #list3 - 동적컨텐츠(SSR)
			System.out.println(doc.select("#list3"));
			System.out.println();
			
		} catch (Exception e) {
			// handle exception
			System.out.println("Ex05.main()");
			e.printStackTrace();
		}

	}

}
