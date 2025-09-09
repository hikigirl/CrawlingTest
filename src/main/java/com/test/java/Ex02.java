package com.test.java;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Ex02 {

	public static void main(String[] args) {
		try {
			String url = "https://www.moviechart.co.kr/rank/boxoffice";
			
			Document doc = Jsoup.connect(url).get();
			
			//System.out.println(doc.html());
			
			//영화 제목들을 가져오기
			//크롤링에서 중요한것 -> 내가 원하는 데이터를 어떻게 찾아갈지
			//listTable 클래스로 찾기
			
			Elements list = doc.select(".listTable tr");
			//System.out.println(list.size());
			
			list.remove(0); //첫번째 열(header) 삭제
			
			for (Element tr : list) {
//				System.out.println(tr);
//				System.out.println();
				String title = tr.select(".title > a").text();
				System.out.println(title);
				System.out.printf("%s - %s - %s\n"
						, tr.select(".date").text()
						, tr.select(".audience").text()
						, tr.select(".cumulative").text()
						);
				//영화 상세 페이지
				String href = "https://www.moviechart.co.kr" + tr.select(".title > a").attr("href");
				//System.out.println(href);
				Document subdoc = Jsoup.connect(href).get();
				String director 
					= subdoc.select(".movieInerInfo-list li:nth-child(3) dt").text();
//				String director = subdoc.select("#content > div.info > div > div.movieIner > div.movieIner__text > div > ul > li:nth-child(3) > dl > dt").text();
				System.out.println("감독: " + director);
				
//				System.out.println(subdoc.html());
//				#content > div.info > div > div.movieIner > div.movieIner__text > div > ul > li:nth-child(3) > dl > dt
				
				System.out.println();
			}
			
		} catch (Exception e) {
			// handle exception
			System.out.println("Ex02.main()");
			e.printStackTrace();
		}

	}

}
