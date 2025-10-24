package Week6.Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Week5.Day2.ProjectSpecificMethod;

public class dyanmicParameterized extends ProjectSpecificMethod{
	@DataProvider(name="fetchData")
	
	public String[][] dyanmic() {
		String[][]data=new String[2][3];
		data[0][0]="gaja";
		data[0][1]="gajav";
		data[0][2]="desgaja";
		
		data[1][0]="1gaja";
		data[1][1]="2gaja";
		data[1][2]="desgaja";
		
		return data;
		
	}
	
	
@Test(dataProvider="fetchData")
public void dyanmic(String Name,String CompanyName,String Description) throws InterruptedException {
	
	driver.findElement(By.xpath("//div[@class='slds-icon-waffle']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@aria-label='View All Applications']")).click();
	Actions act= new Actions(driver);

	WebElement legal = driver.findElement(By.xpath("//p[text()='Legal Entities']"));
	act.scrollToElement(legal).perform();
	legal.click();
	
	driver.findElement(By.xpath("//div[@title='New']")).click();
	//driver.findElement(By.xpath("//div[text()='New']")).click()
	driver.findElement(By.xpath("//input[@name='Name']")).sendKeys(Name);
	driver.findElement(By.xpath("//input[@name='CompanyName']")).sendKeys(CompanyName);
	driver.findElement(By.xpath("//label[text()='Description']//following::textarea")).sendKeys(Description);
	WebElement click1 = driver.findElement(By.xpath("//span[text()='--None--']"));
	act.scrollToElement(click1).perform();
	driver.executeScript("arguments[0].click();", click1);
	WebElement click2 = driver.findElement(By.xpath("//span[@title='Active']"));
	act.scrollToElement(click2).perform();
	 driver.findElement(By.xpath("//button[text()='Save']")).click();
	
	String acts = driver.findElement(By.xpath("//slot[@name='primaryField']/lightning-formatted-text")).getText();

		




	}

}
