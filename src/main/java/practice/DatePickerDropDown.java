package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDropDown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 WebDriver driver = new ChromeDriver();
			
			driver.get("https://testautomationpractice.blogspot.com/");

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			driver.findElement(By.xpath("//input[@id='txtDate']")).click();
			
			selectDate( "21","Feb","2018",driver);
	}
	
	public static void selectDate(String date,String month, String year, WebDriver driver) {
		
		WebElement monthElement = driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		
		Select selectMonth = new Select(monthElement);
		
		selectMonth.selectByVisibleText(month);
		
		WebElement yearElement = driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		
        Select selectYear = new Select(yearElement);
		
        selectYear.selectByVisibleText(year);
        
        driver.findElement(By.xpath("//a[@data-date='" + date + "']")).click();
	}

}
