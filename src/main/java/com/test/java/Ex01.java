package com.test.java;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

public class Ex01 {

	public static void main(String[] args) {
		//Ex01.java
		try {
			String url = "https://jsoup.org/";
			
			//접속해서 읽어온 문서 내용을 전부 담고있는 객체
			// - JavaScript의 document 객체와 거의 유사함
			Document doc = Jsoup.connect(url).get();
			
			//System.out.println(doc.html()); //페이지 우클릭해서 소스 보기 했을 때와 동일한 결과
			//System.out.println();
			
			
//			doc.getElementById(url);
//			doc.getElementsByClass(url);
//			doc.select(url);
			Elements list = doc.select(".content > .col1 > h1");
			System.out.println(list);
			System.out.println(list.get(0).text());
			
		} catch (Exception e) {
			//handle exception
			System.out.println("Ex01.main()");
			e.printStackTrace();
		}
	}

}
