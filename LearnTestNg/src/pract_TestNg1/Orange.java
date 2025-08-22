package pract_TestNg1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Orange {
	WebDriver drop = new ChromeDriver();
	
  @Test(priority = 2)
  public void Invalid() {
	  
		drop.manage().window().maximize();
		//Thread.sleep(4000);
		drop.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Thread.sleep(3500);
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("sraidhar");
		
		//Thread.sleep(2000);
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Ramu");
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//button[@type='submit']")).click();
		
		//Thread.sleep(2000);
		
		WebElement error = drop.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']"));
		
		System.out.println("Enter valid credentials : " + error.getText());
		
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
  }
  
  @Test(priority = 1)
  public void valid() {
	//  WebDriver drop = new ChromeDriver();
		drop.manage().window().maximize();
		//Thread.sleep(4000);
		drop.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Thread.sleep(3500);
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		
		//Thread.sleep(2000);
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		drop.findElement(By.xpath("//button[@type='submit']")).click();
		
		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		
		drop.navigate().back();
		
		//Thread.sleep(2000);
		
//		drop.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
//		
//		WebElement error = drop.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']"));
//		
//		System.out.println("Enter valid credentials : " + error.getText());
  }
}
