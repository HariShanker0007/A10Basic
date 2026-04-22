package javaScript;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import actions.Click;

public class ScrollIntoView {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://www.amazon.in/");
	Thread.sleep(3000);
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.flipkart.com/");
	//driver.findElement(By.id("twotabsearchtextbox")).sendKeys(Keys.SHIFT,"mobiles");
	
	
	
	
	
//	driver.get("https://doodles.google/");
//	Thread.sleep(2000);
//	WebElement nowBtn = driver.findElement(By.xpath("//a[@data-g-cta_text='Play now']"));
//	JavascriptExecutor js = (JavascriptExecutor)driver;
//	js.executeScript("arguments[0].scrollIntoView(true)", nowBtn);
}
}
