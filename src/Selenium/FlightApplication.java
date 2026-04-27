package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightApplication {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.manage().deleteAllCookies();
		 driver.manage().window().maximize();
		 driver.get("https://flights.qedgetech.com/");
		 driver.findElement(By.name("email")).sendKeys("shivapankanti@gmail.com");
		 driver.findElement(By.name("password")).sendKeys("Hellrider619#");
		 driver.findElement(By.xpath("//button[@type='submit']")).click();
		 driver.findElement(By.xpath("//input[@name ='price_class' and @value ='Business']")).click();
		

	}

}
