package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicWebTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
			
			driver.get("https://testautomationpractice.blogspot.com/");

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			
			int noOfPages= driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
			
			int noOfColumns = driver.findElements(By.xpath("//table[@id='productTable']//th")).size();
			
			int noOfRows = driver.findElements(By.xpath("//table[@id='productTable']//tr")).size();
			
		    System.out.println("rows:" + noOfRows +"\t" +"cols:" +noOfColumns);
		    
			//1. Print all elements of the table
			
			for(int p=1; p<=noOfPages; p++) {
			
				driver.findElement(By.xpath("//ul[@id='pagination']/li["+p+"]")).click();
				
			for(int i=1; i<noOfRows; i++) {
				
				for( int j=1; j<noOfColumns;j++) {
					
					 System.out.print(driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]/td["+j+"]")).getText() + "\t");
				}
				
				System.out.println();
				
				for( int j=4; j<=noOfColumns;j++) {
					
					 driver.findElement(By.xpath("//table[@id='productTable']//tr["+i+"]/td["+j+"]//input[@type='checkbox']")).click();
				}
			}
		}

	}
}

