package prac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class XpathByText {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(2000);
		
		/*WebElement day = driver.findElement(By.id("day"));
		Select s1 = new Select(day);
		s1.selectByVisibleText("10");
		Thread.sleep(2000);
		
		/*WebElement month = driver.findElement(By.id("month"));
		Select s2 = new Select(month);
		s2.selectByValue("May");
		Thread.sleep(2000);*/
		
		
		/*WebElement year = driver.findElement(By.id("year"));
		Select s3 = new Select(year);
		s3.selectByValue("2024");
		Thread.sleep(2000);*/
		
		WebElement e = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(e);
		
		s.selectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(3000);
		s.deselectByVisibleText("Mens Cotton Jacket...");
		Thread.sleep(2000);
		
		driver.quit();

	    
	}
}
