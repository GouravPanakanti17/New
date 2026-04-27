package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Gmail {

	public static void main(String[] args) {
	 System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
	 WebDriver driver = new ChromeDriver();
	 driver.manage().deleteAllCookies();
	 driver.manage().window().maximize();
	 driver.get("http://google.com");
	 driver.findElement(By.linkText("Gmail")).click();
	 String url = driver.getCurrentUrl().toLowerCase();
	 System.out.println(url);
	 
	 if(url.contains("gmail"))
	 {
		 System.out.println("Test case passed");
	 }
	 else 
	 {
		 System.out.println("Test case failed");
	 }

	}

}
