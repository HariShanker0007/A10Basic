package webElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Actions {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	WebElement search = driver.findElement(By.id("small-searchterms"));
	System.out.println(search.getAriaRole());

	//Click
	search.click();
	
	//sendKeys
	search.sendKeys("Earphones");
	Thread.sleep(2000);
	
	//submit
//	search.submit();
	
	//clear

	
	
	
}
}
