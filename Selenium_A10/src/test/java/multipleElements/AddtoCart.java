package multipleElements;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddtoCart {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.amazon.in/");
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("pc",Keys.ENTER);
	 List<WebElement> cartBtn = driver.findElements(By.name("submit.addToCart"));
//	 for (int i = 0; i <5; i++) {
//		cartBtn.get(i).click();
//	}
	 int size = cartBtn.size();
	 for (int i = size - 1; i >= size - 5; i--) {
		    cartBtn.get(i).click();
		    Thread.sleep(1000);
		}
	 
	 
	 
	 
	 
	 
//	 for (WebElement cart : cartBtn) {
//		cart.click();
//		Thread.sleep(1000);
//	}
//	List<WebElement> links = driver.findElements(By.tagName("a"));
//	for (WebElement webElement : links) {
//		System.out.println(webElement.getText());
//	}
}
}
