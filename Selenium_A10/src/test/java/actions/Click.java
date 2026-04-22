package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://vinothqaacademy.com/mouse-event/");
		WebElement btn = driver.findElement(By.id("textbox"));
		Actions act = new Actions(driver);
		// Click(WE) and Click
	//	act.moveToElement(btn).click().perform();
		act.click(btn).perform();
	}
}
