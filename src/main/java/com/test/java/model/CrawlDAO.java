package com.test.java.model;

import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class CrawlDAO {

	public List<MovieDTO> list() {
		// Jsoup을 사용한 크롤링 작업
		
		try {
			List<MovieDTO> mlist = new ArrayList<MovieDTO>();
			
			String url = "https://www.moviechart.co.kr/rank/boxoffice";

			Document doc = Jsoup.connect(url).get();
			Elements list = doc.select(".listTable tr");
			list.remove(0);
			
			for (Element tr : list) {
				String title = tr.select(".title > a").text();
				String date = tr.select(".date").text();
				
				String href = "https://www.moviechart.co.kr" + tr.select(".title > a").attr("href");
				
				Document subdoc = Jsoup.connect(href).get();
				
				String director = subdoc.select(".movieInerInfo-list li:nth-child(3) dt").text();
				String actor = subdoc.select(".movieInerInfo-list li:nth-child(4) dt").text();
				String poster = subdoc.select("#content > div.info > div > div.movieIner > div.poster > a > img").attr("src");
				
				poster = poster.substring(poster.indexOf("http"));
				
				//영화 1개 -> moviedto 객체 1개
				MovieDTO dto = new MovieDTO();
				dto.setTitle(title);
				dto.setDate(date);
				dto.setDirector(director);
				dto.setActor(actor);
				dto.setPoster(poster);
				
				mlist.add(dto);
				
			}
			return mlist;

		} catch (Exception e) {
			// handle exception
			System.out.println("CrawlDAO.list()");
			e.printStackTrace();
		}

		return null;
	}

}
