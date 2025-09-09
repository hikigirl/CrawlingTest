package com.test.java;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Ex06 {

	public static void main(String[] args) {
		// Ex06.java
		// CSR 방식의 동적 컨텐츠를 크롤링
		// - Selenium, HTMLUnit 등...

		// Selenium
		// - 크롤링만을 위한 도구는 아님(X)
		// - 자동화 테스트 도구(사람 대신에 브라우징 해주는 프로그램)
		// m1();
		m2();

	}

	private static void m2() {
		String webDriverID = "webdriver.chrome.driver";
		String path = "C:\\dev\\chromedriver-win64\\chromedriver.exe";
		System.setProperty(webDriverID, path);

		ChromeOptions options = new ChromeOptions();

		WebDriver driver = new ChromeDriver(options);

		String url = "http://lms1.sist.co.kr/worknet/SLogin.asp";
		driver.get(url);

		// #strLoginID
		// #strLoginPwd
		// .login-btn > input[type=submit]
		driver.findElement(By.id("strLoginID")).sendKeys("홍선민");
		driver.findElement(By.id("strLoginPwd")).sendKeys("8342");
		driver.findElement(By.cssSelector(".login-btn > input[type=submit]")).click();

		// 페이지 전환 -> 중간에 잠시 쉬었다 가기
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			// handle exception
			System.out.println("Ex06.m2()");
			e.printStackTrace();
		}

		// #content div.popbtmbtn_section > div > a:nth-child(9)
		driver.findElement(By.cssSelector("#content div.popbtmbtn_section > div > a:nth-child(9)")).click();

		// 0.5초쉬기
		try {
			Thread.sleep(500);
		} catch (Exception e) {
			// handle exception
			System.out.println("Ex06.m2()");
			e.printStackTrace();
		}
		driver.findElement(By.id("saveBt")).click();

		try {
			Thread.sleep(500);
		} catch (Exception e) {
			System.out.println("Ex06.m2()");
			e.printStackTrace();
		}

		// formBD_SUBJECT
		driver.findElement(By.cssSelector("input[name='formBD_SUBJECT']")).sendKeys("자동화 관련 문의사항입니다");

	}

	private static void m1() {
		String webDriverID = "webdriver.chrome.driver";
		String path = "C:\\dev\\chromedriver-win64\\chromedriver.exe";
		System.setProperty(webDriverID, path);

		ChromeOptions options = new ChromeOptions();

		WebDriver driver = new ChromeDriver(options);

		String url = "http://localhost:8080/crawl/ex04.do";
		driver.get(url);

		WebElement h1 = driver.findElement(By.tagName("h1"));
		System.out.println(h1.getText());

		WebElement txt1 = driver.findElement(By.id("txt1"));
		txt1.sendKeys("홍길동");

		WebElement btn1 = driver.findElement(By.id("btn1"));
		// btn1.click();

		// WebElement list2 = driver.findElement(By.id("list2"));
		List<WebElement> list2 = driver.findElements(By.cssSelector("#list2 > li"));

		for (WebElement li : list2) {
			System.out.println(li.getText());
		}

	}

}
