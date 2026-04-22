package dropDown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelectFE {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://business.facebook.com/signup");
		
		driver.findElement(By.id("day")).sendKeys("14");
		driver.findElement(By.id("month")).sendKeys("Nov");
		driver.findElement(By.id("year")).sendKeys("2024");
		
		
	}
}
