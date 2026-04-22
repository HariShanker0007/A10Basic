package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementXY {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.flipkart.com/");
	driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
	Thread.sleep(2000);
	WebElement moreBtn = driver.findElement(By.xpath("//span[.='More']"));
	Actions act = new Actions(driver);
	act.moveToElement(moreBtn).perform();
	Thread.sleep(2000);
	act.moveToElement(moreBtn, -145,130).perform();
}
}
