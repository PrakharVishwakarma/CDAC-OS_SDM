package com.sunbeam;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

class JsDemo16Tests {
	ChromeDriver driver;
	@BeforeEach
	void setUp() throws Exception {
		ChromeOptions opts = new ChromeOptions();
		opts.addArguments("--headless"); // open browser in background (no window visible)
		driver = new ChromeDriver(opts);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String url = "https://nilesh-g.github.io/learn-web/JS/demo16.html";
		driver.get(url);
	}
	
	@AfterEach
	void tearDown() {
		driver.quit();
	}

	@Test
	void testFormSubmitted() {
		WebElement nameInput = driver.findElement(By.id("nameInput"));
		nameInput.sendKeys("Nilesh Ghule");
		
		WebElement emailInput = driver.findElement(By.id("emailInput"));
		emailInput.sendKeys("nilesh@gmai.com");
		
		WebElement mobileInput = driver.findElement(By.id("mobileInput"));
		mobileInput.sendKeys("9527133188");
		
		WebElement queryInput = driver.findElement(By.id("queryInput"));
		queryInput.sendKeys("What is placement stats of CP-AC course?");
		
		WebElement submitInput = driver.findElement(By.cssSelector("input[type=submit]"));
		submitInput.click();

		WebElement msgSpan = driver.findElement(By.id("msg"));
		String msg = msgSpan.getText();
		String expected = "Form Submitted";
		assertEquals(expected, msg);
	}
	
	@Test
	void testValidationError() {
		WebElement nameInput = driver.findElement(By.id("nameInput"));
		nameInput.sendKeys("Nilesh Ghule");
		
		WebElement emailInput = driver.findElement(By.id("emailInput"));
		emailInput.sendKeys("nilesh@gmai.com");
		
		WebElement mobileInput = driver.findElement(By.id("mobileInput"));
		mobileInput.sendKeys("9527133188123");
		
		WebElement queryInput = driver.findElement(By.id("queryInput"));
		queryInput.sendKeys("What is placement stats of CP-AC course?");
		
		WebElement submitInput = driver.findElement(By.cssSelector("input[type=submit]"));
		submitInput.click();

		WebElement msgSpan = driver.findElement(By.id("msg"));
		String msg = msgSpan.getText();
		String expected = "Validation Error";
		assertEquals(expected, msg);
	}
}
