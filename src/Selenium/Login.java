package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Login {

	public static void main(String[] args) {
	
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("uid")).sendKeys("mngr629857");
		driver.findElement(By.name("password")).sendKeys("mAqEjUr");
		driver.findElement(By.name("btnLogin")).click();
		}

}
