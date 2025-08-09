package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
		// Right Click Context
		  Actions act = new Actions(driver);
		  WebElement rightClickButton = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		  act.contextClick(rightClickButton).perform();
	        Thread.sleep(3000);
	        
	   // Double Click Context(Copy)
	        WebElement doubleClickButton = driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[3]"));
	        act.doubleClick(doubleClickButton).perform();
	        Thread.sleep(2000);
	        driver.switchTo().alert().accept();
	        
	        
	        
	        }

}
