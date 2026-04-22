package webElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DomPropAndAttri {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	WebElement search = driver.findElement(By.id("small-searchterms"));
	System.out.println("===Before Entering Value===");
	System.out.println(search.getDomAttribute("value"));
	System.out.println(search.getDomProperty("value"));
	search.sendKeys("Mobiles");
	System.out.println("===After Entering Value===");
	System.out.println(search.getDomAttribute("value"));
	System.out.println(search.getDomProperty("value"));
}
}
