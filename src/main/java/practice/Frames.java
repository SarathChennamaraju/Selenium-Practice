package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		    WebDriver driver = new ChromeDriver();
			
			driver.get("https://ui.vision/demo/webtest/frames/");

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			//Frame 1
			
			WebElement frame1 = driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
			
			driver.switchTo().frame(frame1);
			
			driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Sharath");
			
			//Frame 2
			
			driver.switchTo().defaultContent(); //Comes out from the frame to the page. 
			
			WebElement frame2 = driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
			
			driver.switchTo().frame(frame2);
			
			driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Sharath");
			
			//Frame 3
			
			driver.switchTo().defaultContent();
			
			WebElement frame3 = driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
			
			driver.switchTo().frame(frame3);
			
			driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Sharath");
			
			//nested frame inside frame 3
			
			driver.switchTo().frame(0); // switching to child frame
			
			
			driver.findElement(By.xpath("//div[@id='i9']//div[@class='AB7Lab Id5V1']")).click();
			
	//		Actions action = new Actions(driver);
			
	//		action.scrollToElement(driver.findElement(By.xpath("//div[@id='i21']//div[@class='rq8Mwb']"))).pause(1000).perform();
			
			driver.findElement(By.xpath("//div[@id='i21']//div[@class='uHMk6b fsHoPb']")).click();
			
			driver.findElement(By.xpath("//div[@class='uArJ5e UQuaGc YhQJj zo8FOc ctEux']//span[@class='l4V7wb Fxmcue']")).click();
			
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			WebElement input = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//input[@type='text']")
			    )
			);

			wait.until(ExpectedConditions.elementToBeClickable(input)); //check in wait mechanisms concept very important.

			input.sendKeys("Sharath");
			
		//	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Sharath");
			
			driver.findElement(By.xpath("//textarea[@aria-label='Your answer']")).sendKeys("Sharath");
			
			driver.findElement(By.xpath("//span[contains(text(),'Submit')]")).click();
			
		    //Frame 4
			
			driver.switchTo().defaultContent(); //directly comes out of all the frames to the page.
			
			WebElement frame4 = driver.findElement(By.xpath("//frame[@src='frame_4.html']"));
			
			driver.switchTo().frame(frame4);
			
			driver.findElement(By.xpath("//input[@name='mytext4']")).sendKeys("Sharath");
			
			//Frame 5
			
            driver.switchTo().defaultContent(); //directly comes out of all the frames to the page.
			
			WebElement frame5 = driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
			
			driver.switchTo().frame(frame5);
			
			driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Sharath");
			
			driver.findElement(By.linkText("https://a9t9.com")).click();
			
			System.out.println(driver.findElement(By.xpath("//img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']")).isDisplayed()); //Assignment answer.
			

			
			
			
			
			
			
			
			
			

}
	
}
