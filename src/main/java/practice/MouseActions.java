package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		Actions action = new Actions(driver);
		
		action.moveToElement(driver.findElement(By.xpath("//button[text()='Point Me']"))).pause(5000).perform();
		
		action.doubleClick(driver.findElement(By.xpath("//button[text()='Copy Text']"))).perform();
		
		action.dragAndDrop(driver.findElement(By.xpath("//div[@id='draggable']")), driver.findElement(By.xpath("//div[@id='droppable']"))).perform();
		
	
		
	    WebElement min_slider = driver.findElement(By.xpath("(//div[@id='slider-range']//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[1]"));
	    
	    System.out.println(min_slider.getLocation());
	    
	    action.dragAndDropBy(min_slider, 16, 0).perform();
	    
	    System.out.println(min_slider.getLocation());
	    
	    WebElement max_slider = driver.findElement(By.xpath("(//div[@id='slider-range']//span[@class='ui-slider-handle ui-corner-all ui-state-default'])[2]"));
	    
	    System.out.println(max_slider.getLocation());
	    
	    action.dragAndDropBy(max_slider, -41, 0).perform();
	    
	    System.out.println(max_slider.getLocation());
	}

}


