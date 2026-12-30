package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


        WebDriver driver = new ChromeDriver();
	
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		int noOfColumns = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		
		int noOfRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		//1. Print all elements of the table
		
		for(int i=2; i<=noOfRows; i++) {
			
			for( int j=1; j<=noOfColumns;j++) {
				
				 System.out.print(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+i+"]/td["+j+"]")).getText() + "\t");
			}
			
			System.out.println();
		}
	}

}
