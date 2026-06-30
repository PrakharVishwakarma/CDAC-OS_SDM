package com.sunbeam;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// Web Scraping using Selenium
public class Demo02Main {
	public static void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		// instantiate web driver
		ChromeDriver driver = new ChromeDriver();
		// open a page in browser
		String url = "https://nilesh-g.github.io/learn-web/HTML/demo08.html";
		driver.get(url);
		delay(2000);
		// get the title of the page
		String title = driver.getTitle();
		System.out.println("Page Title: " + title);
		System.out.println();
		// get headers h3 in the page
		List<WebElement> h3Elems = driver.findElements(By.tagName("h3"));
		for (WebElement h3 : h3Elems)
			System.out.println("h3 Header: " + h3.getText());
		System.out.println();
		// get ul li items in the page
		List<WebElement> liElems = driver.findElements(By.cssSelector("ul > li"));
		for (WebElement li : liElems)
			System.out.println("ul list item : " + li.getText());
		System.out.println();
		// get 2nd ol li items in the page
		List<WebElement> olliElems = driver.findElements(By.xpath("/html/body/ol[2]/li"));
		for (WebElement li : olliElems)
			System.out.println("ol list item : " + li.getText());		
		// close all windows opened by the driver
		driver.quit();
	}
}
