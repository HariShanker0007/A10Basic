package dropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindFB {
public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.facebook.com/reg/");
	driver.findElement(By.id("day")).sendKeys("25");
	driver.findElement(By.id("month")).sendKeys("Jul");
	driver.findElement(By.id("year")).sendKeys("1999");
}
}
