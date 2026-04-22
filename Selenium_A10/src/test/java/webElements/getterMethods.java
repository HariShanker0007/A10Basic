package webElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getterMethods {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.netflix.com/in/");
		WebElement sign = driver.findElement(By.xpath("//a[.='Sign In']"));
		System.out.println(sign.getText());
		System.out.println(sign.getAttribute(null));
		sign.submit();
		
	}
}
