package Selenium;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMTable {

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
		 driver.findElement(By.name("firstName")).sendKeys("Gourav");
		 driver.findElement(By.name("lastName")).sendKeys("P");
		 
		String id = driver.findElement(By.id("employeeId")).getAttribute("value");
		System.out.println(id);
		driver.findElement(By.id("btnSave")).click();
		driver.findElement(By.linkText("Employee List")).click();
		driver.findElement(By.name("empsearch[id]")).sendKeys(id);
		driver.findElement(By.id("searchBtn")).click();
		WebElement table_name =driver.findElement(By.id("resultTable"));
		List<WebElement> rows = table_name.findElements(By.tagName("tr"));
		List<WebElement> cols = rows.get(1).findElements(By.tagName("td"));  
		String emp_id = cols.get(1).getText();
		
		if(id.equalsIgnoreCase(emp_id))
		{
			System.out.println("Test pass");
		}
		else
		{
			System.out.println("Test fail");
		}
		
	}
}
