package JavaPractice;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileSystemUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshot {

	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 driver.manage().deleteAllCookies();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS );
		 driver.get("http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login");
		 
		 TakeScreenshot ts = (TakeScreenshot)driver;
		 File src = ((TakesScreenshot) ts).getScreenshotAs(OutputType.FILE);
		 FileUtils.copyDirectory(src, new File("D:\\Selenium\\Screenshot\\Gourav.png"));
		 
		 

	}

}
