package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get("http://facebook.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Create new account")).click();
		String pgtitle = driver.getTitle();
		System.out.println(pgtitle);
		
		if(pgtitle.contains("Sign up"))
		{
			System.out.println("Test case Passed");
		}
		else
		{
			System.out.println("test case failed");
		}
			
		

	}

}
