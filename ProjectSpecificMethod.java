package Week5.Day2;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ProjectSpecificMethod {
	public ChromeDriver driver;
	@Parameters({"url","user","password"})
    
	@BeforeMethod
	public void precondition (String url,String username,String password)   {
		
		ChromeOptions option = new ChromeOptions();
		//option.addArguments("--user-data-dir=C:\\Users\\Partha\\Salesforce");
		option.addArguments("--disable-notifications");

		 driver = new ChromeDriver(option);

		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.id("username")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("Login")).click();
	}
		
		@AfterMethod
		
		public void postcondition() {
		
		//	driver.close();
		

	}

}
