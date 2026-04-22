package prac;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndex {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Facebook")).click();
	String pId = driver.getWindowHandle();
	Set<String> allIds = driver.getWindowHandles();
	allIds.remove(pId);
	for (String string : allIds) {
		driver.switchTo().window(string);
		System.out.print(driver.getTitle());
		driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("Kavya Small");
	}
	
	
}
}
