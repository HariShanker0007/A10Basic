package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedIframe {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		WebElement element = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		driver.switchTo().frame(element);
		System.out.println(driver.findElement(By.xpath("//p[.='Admin@gmail.com']")).getText());
	//	WebElement frame = driver.findElement(By.xpath("//iframe"));
		driver.switchTo().frame(0);
		driver.findElement(By.id("email")).sendKeys("HHHAHA");
	}
}
