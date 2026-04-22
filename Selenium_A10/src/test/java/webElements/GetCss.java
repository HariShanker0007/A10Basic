package webElements;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCss {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://x.com/");
		WebElement getSTarted = driver.findElement(By.xpath("//span[.='Create account']"));
		System.out.println(getSTarted.getCssValue("border"));
//		System.out.println(getSTarted.getSize());
//		System.out.println(getSTarted.getLocation());
		System.out.println(getSTarted.getRect().getDimension());
		System.out.println(getSTarted.getRect().getPoint());
		System.out.println(getSTarted.getAriaRole());
	}
}
