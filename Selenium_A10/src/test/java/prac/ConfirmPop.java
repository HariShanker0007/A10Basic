package prac;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmPop {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://practice-automation.com/popups/");
//		driver.findElement(By.id("confirm")).click();
//		System.out.println(ale.getText());
//		ale.dismiss();
		driver.findElement(By.id("prompt")).click();
		Alert ale=driver.switchTo().alert();
		System.out.println(ale.getText());
		Thread.sleep(2000);
		ale.sendKeys("Lathika");
		Thread.sleep(2000);
		ale.accept();
		Thread.sleep(1000);
//		driver.quit();
	}
}
