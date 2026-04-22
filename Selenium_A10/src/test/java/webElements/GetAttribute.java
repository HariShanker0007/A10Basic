package webElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttribute {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobiles", Keys.ENTER);

		// Click on First 5 web Elements
		List<WebElement> cartBtn = driver.findElements(By.name("submit.addToCart"));
		for (int i = 0; i <= 4; i++) {
			cartBtn.get(i).click();
		}

		Thread.sleep(3000);
		WebElement numCart = driver.findElement(By.id("nav-cart"));
		System.out.println(numCart.getAttribute("aria-label"));
	}
}
