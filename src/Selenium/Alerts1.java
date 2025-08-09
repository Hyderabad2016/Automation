package Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Alerts1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button")).click();
		Alert simpleAlert = driver.switchTo().alert();
		Thread.sleep(3000);
        simpleAlert.accept();
	    //Thread.sleep(3000);

		
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"CancelTab\"]")).click();
		Alert confirmAlert = driver.switchTo().alert();
		Thread.sleep(3000);
        confirmAlert.dismiss();
		//Thread.sleep(3000);
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
		driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button")).click();
		Alert promptAlert = driver.switchTo().alert();
		promptAlert.sendKeys("Rishi Tester");
		Thread.sleep(3000);

		promptAlert.accept();
		//Thread.sleep(5000);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
