package prac;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	WebElement Search = driver.findElement(By.id("small-searchterms"));
	System.out.println("--Before Entering th Value--");
	System.out.println(Search.getDomAttribute("value"));
	System.out.println(Search.getDomProperty("value"));
	System.out.println("=========================");
	Search.sendKeys("Mobiles");
	System.out.println("--After Entering th Value--");
	System.out.println(Search.getDomAttribute("value"));
	System.out.println(Search.getDomProperty("value"));
	
	System.out.println(Search.getAriaRole());
	
}
}
