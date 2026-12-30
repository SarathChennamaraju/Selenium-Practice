package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        WebDriver driver = new ChromeDriver();
	
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Select Dropdown.
		
		//1. select option from dropdown.
		
		WebElement countryDropdownElement = driver.findElement(By.xpath("//select[@id='country']"));
		
		Select countrySelect = new Select(countryDropdownElement);
		
		countrySelect.selectByVisibleText("India");
		
		//2. Get Text of All Options.
		
		List<WebElement> countryOptions = countrySelect.getOptions(); // this is the easier one since no need to find the locators. this option present only for select dropdown.
		
		//                (OR)   
		
	//	List<WebElement> countryOptions = driver.findElements(By.xpath("//select[@id='country']//option"));
		
    //                    (OR) 
		
	// 	List<WebElement> countryOptions = countryDropdownElement.findElements(By.tagname("option")));
		
		System.out.println(countryOptions.size());
		
		for(WebElement countryOption: countryOptions ) {
			
			System.out.println(countryOption.getText());
		}
		
		//
		
	}

}
