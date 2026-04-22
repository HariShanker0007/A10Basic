package popup;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class HiddenDiv {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.makemytrip.com/flights/");
		driver.findElement(By.className("commonModal__close")).click();
		Thread.sleep(3000);
		Actions act= new Actions(driver);
		act.moveByOffset(80,95).click().perform();
		driver.findElement(By.xpath("//p[@data-cy='departureDate']")).click();
		driver.findElement(By.xpath("//img[@alt='minimize']")).click();
		
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[@aria-label='Sat Oct 24 2026']")).click();
			} catch (Exception e) {
				driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}
		}
	}
}
