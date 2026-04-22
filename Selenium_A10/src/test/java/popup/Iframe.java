package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.selenium.dev/selenium/web/iframes.html");
		//driver.switchTo().frame("iframe1");
	//	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='formPage.html']")));
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("Sathya HR");	
	}
}
