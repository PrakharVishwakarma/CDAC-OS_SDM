package com.sunbeam;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// Automation using Selenium
public class Demo03Main {
	public static void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://nilesh-g.github.io/learn-web/JS/demo16.html";
		driver.get(url);
		//delay(2000);
		
		WebElement nameInput = driver.findElement(By.id("nameInput"));
		nameInput.sendKeys("Nilesh Ghule");
		delay(2000);
		
		WebElement emailInput = driver.findElement(By.id("emailInput"));
		emailInput.sendKeys("nilesh@gmai.com");
		delay(2000);
		
		WebElement mobileInput = driver.findElement(By.id("mobileInput"));
		mobileInput.sendKeys("9527133188");
		delay(2000);
		
		WebElement queryInput = driver.findElement(By.id("queryInput"));
		queryInput.sendKeys("What is placement stats of CP-AC course?");
		delay(2000);
		
		WebElement submitInput = driver.findElement(By.cssSelector("input[type=submit]"));
		submitInput.click();
		delay(20000);
		
		driver.quit();
	}
}
