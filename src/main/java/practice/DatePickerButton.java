package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DatePickerButton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     
		  WebDriver driver = new ChromeDriver();
			
			driver.get("https://testautomationpractice.blogspot.com/");

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			
			driver.findElement(By.xpath("//input[@id='datepicker']")).click();
			
	//		selectPreviousDate("21","February","2025",driver);
			
			selectFutureDate("21","February","2027",driver);
			
	}
	
	public static void selectPreviousDate(String expectedDate,String expectedMonth,String expectedYear, WebDriver driver) {
		
	while(true) {
		

	   // wait.until(ExpectedConditions.visibilityOfElementLocated
		 String month =   driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		
		String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	
	if(month.equals(expectedMonth) && year.equals(expectedYear)) {
		
	break;
	
	}
	
	driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
}
	
	driver.findElement(By.xpath("//a[@data-date= "+expectedDate+"]")).click();

}
	
	public static void selectFutureDate(String expectedDate,String expectedMonth,String expectedYear, WebDriver driver) {
		
	while(true) {
		

	   // wait.until(ExpectedConditions.visibilityOfElementLocated
		 String month =   driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		
		String year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
	
	if(month.equals(expectedMonth) && year.equals(expectedYear)) {
		
	break;
	
	}
	
	driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
}
	
	driver.findElement(By.xpath("//a[@data-date= "+expectedDate+"]")).click();

}
}

