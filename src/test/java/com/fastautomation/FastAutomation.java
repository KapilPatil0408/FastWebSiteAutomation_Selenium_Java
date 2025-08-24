package com.fastautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FastAutomation {

	public static void main(String[] args) {
		ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("--start-maximized");
		WebDriver driver = new ChromeDriver(chromeOptions);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		driver.get("https://fast.com/");

		By speedValueLocator = By.id("speed-value");
		By speedValueUnitLocator = By.id("speed-units");
		String className = "";

		while (true) {
			WebElement speedValueElement = wait.until(ExpectedConditions.presenceOfElementLocated(speedValueLocator));
			WebElement speedValueUnitElement = wait.until(ExpectedConditions.presenceOfElementLocated(speedValueUnitLocator));
			System.out.println(speedValueElement.getText()+" "+speedValueUnitElement.getText());
			className = speedValueElement.getAttribute("class");

			if (className != null && className.contains("succeeded")) {
				break;
			}	
		}
		WebElement speedValueElement = wait.until(ExpectedConditions.presenceOfElementLocated(speedValueLocator));
		WebElement speedValueUnitElement = wait.until(ExpectedConditions.presenceOfElementLocated(speedValueUnitLocator));
		System.out.println("-------------- Final Speed -------------- ");
		System.out.println(speedValueElement.getText()+" "+speedValueUnitElement.getText());
	}
}
