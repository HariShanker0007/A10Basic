package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleIframe {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://demoapps.qspiders.com/ui/frames/multiple?sublist=2");
		Thread.sleep(2000);
		//Frame 1
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("hari@gmail.com");

		//Back to main page
		driver.switchTo().defaultContent();

		//Frame 2
		driver.switchTo().frame(1);
		driver.findElement(By.id("password")).sendKeys("123456");

	}
}
