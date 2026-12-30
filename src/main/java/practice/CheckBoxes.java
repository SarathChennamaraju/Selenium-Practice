package practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;

public class CheckBoxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

	
		
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		// 1. Clicking one checkbox 
		
		//driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		// 2. Clicking multiple checkboxes 
		
		List<WebElement> text= driver.findElements(By.xpath("//label[@for='days']/parent::div[@class='form-group']/child::div[@class='form-check form-check-inline']"));
		
		List<WebElement> checkBoxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		
		/*for(WebElement checkBox:checkBoxes) {
			
			checkBox.click();
			
		}*/
		
		//3. Select only some checkboxes.
		
        //3a. Only Last 3 checkboxes.
		
		int numberofCheckBoxes = checkBoxes.size();
		
		/*   for(int i=4; i<numberofCheckBoxes; i++) {
        	
        	checkBoxes.get(i).click();
			
		} */
		
        //3b. Select Sunday Thursday Saturday any random 
		
		//** Here, locator is important it should capture the text as well. type=checkbox will not work.

        for(int i=0; i<numberofCheckBoxes; i++) {
        	
        	String date = text.get(i).getText();
        	
           if(date.equals("Sunday") || date.equals("Thursday") || date.equals("Saturday")){
        	   
        	   checkBoxes.get(i).click(); // click on checkbox(not text) based on the if condition.
           }
        }	
        
        //4. Deselect the selected checkboxes.
        
        Thread.sleep(3000);
        
        System.out.print(numberofCheckBoxes);
        
        for(int i=0; i<numberofCheckBoxes; i++) {
        	
        if(checkBoxes.get(i).isSelected()) {
        	
        	//**is selected will be applied only to the checkbox element.
        		
        	checkBoxes.get(i).click();
        
           }
        		
		}
    		} 
		}


		



