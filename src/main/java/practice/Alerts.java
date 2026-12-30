package practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Alerts {
	
	public static void main(String[] args)  {

	WebDriver driver = new ChromeDriver();

	driver.get("https://the-internet.herokuapp.com/javascript_alerts");

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	//***Check switching to multiple windows and tabs.

	
	//There are 4 steps repeated for all the 3 buttons. Click on element, switch to alert, assertion, accept(alert actions). 
	
     driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); //click 
     
     Alert alert = driver.switchTo().alert(); // alert object created only once and used multiple times.
     
     Assert.assertEquals(alert.getText(), "I am a JS Alert"); //validate
    	 
     alert.accept(); //accept
     
     driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
     
     Assert.assertEquals(alert.getText(), "I am a JS Confirm");
     
     alert.accept();
        
     getResult("Sarath",driver);
     

}
	
    public static void getResult(String value,WebDriver driver) {
    	
    driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();
    	
    Alert alert = driver.switchTo().alert(); // alert object created only once and used multiple times.
    
    alert.sendKeys(value);
    
    alert.accept();
    
    String result= driver.findElement(By.xpath("//p[@id='result']")).getText();
    
    String[] value1= result.split(":");
    
    Assert.assertEquals(value1[1].trim(), value);

}
}