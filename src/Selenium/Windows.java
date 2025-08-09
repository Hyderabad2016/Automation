package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Windows {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver = new EdgeDriver();
	     driver.get("https://demo.automationtesting.in/Windows.html");
	     driver.manage().window().maximize();
	     
	     driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a")).click();
	     Thread.sleep(3000);
	     driver.findElement(By.xpath("//*[@id=\"Tabbed\"]/a/button")).click();
	   // Thread.sleep(3000);
	     
	     driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a")).click();
	     Thread.sleep(3000);
	     driver.findElement(By.xpath("//*[@id=\"Seperate\"]/p")).click();
	    // Thread.sleep(3000);
	     
	     driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a")).click();
	     Thread.sleep(3000);
	     driver.findElement(By.xpath("//*[@id=\"Multiple\"]/button")).click();
	     
	}

}
