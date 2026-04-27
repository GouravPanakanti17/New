package Selenium;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRM {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.manage().deleteAllCookies();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS );
		 driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		 driver.findElement(By.id("txtUsername")).sendKeys("Admin");
		 driver.findElement(By.name("txtPassword")).sendKeys("Qedge123!@#");
		 driver.findElement(By.id("btnLogin")).click();
		 driver.findElement(By.id("menu_pim_viewPimModule")).click();
		 driver.findElement(By.linkText("Add Employee")).click();
		 driver.findElement(By.id("firstName")).sendKeys("Gourav");
		 driver.findElement(By.id("lastName")).sendKeys("Panakanti");
		 driver.findElement(By.id("employeeId")).clear();
		 driver.findElement(By.id("employeeId")).sendKeys("0963");
		 driver.findElement(By.id("btnSave")).click();
		 

	}

}
