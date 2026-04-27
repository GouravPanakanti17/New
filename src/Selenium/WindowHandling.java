package Selenium;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandling {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.manage().deleteAllCookies();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS );
		 driver.get("https://gmail.com");
		 driver.findElement(By.linkText("Help")).click();
		 Set<String> allwindows =driver.getWindowHandles();
		 
		Object[] temp = allwindows.toArray();
		 String window1 = temp[0].toString();
		 String window2 = temp[1].toString();
		 
		 driver.switchTo().window(window2);
		 driver.findElement(By.linkText("Community")).click();
		 driver.switchTo().window(window1);
		 driver.findElement(By.name("identifier")).sendKeys("shivapankanti@gmail.com");
		
		
		

	}

}
