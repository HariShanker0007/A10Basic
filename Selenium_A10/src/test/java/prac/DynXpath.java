package prac;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DynXpath {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce");
	Thread.sleep(1000);
	driver.navigate().refresh();
	driver.findElement(By.id("user-name")).sendKeys("standard_user");
	driver.findElement(By.id("password")).sendKeys("secret_sauce"); 
	
	
//	user.sendKeys("standard_user");
//	pass.sendKeys("secret_sauce");
//	Thread.sleep(1000);
//	driver.navigate().refresh();
//	user.sendKeys("standard_user");
//	pass.sendKeys("secret_sauce");
	
	
	
	
	
	
	
	
	
//	driver.findElement(By.id("login-button")).click();		
//	List<WebElement> names = driver.findElements(By.xpath("//div[@data-test='inventory-item-name']"));
////	for (WebElement webElement : names) {
////		//String textName = webElement.getText();
////		driver.findElement(By.xpath("//div[.='"+webElement.getText()+"']")).click();
////		Thread.sleep(2000);
////		driver.navigate().back();	
////	}
}
}
