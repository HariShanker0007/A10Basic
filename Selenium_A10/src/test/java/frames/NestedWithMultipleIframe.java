package frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NestedWithMultipleIframe {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		Thread.sleep(2000);
		
		// Frame 0 (Normal frame)
		driver.switchTo().frame(0);
		System.out.println(driver.findElement(By.xpath("//p[.='Admin@1234']")).getText());

		// Frame 0 --> Frame 0
		driver.switchTo().frame(0);

		// Frame 0 --> Frame 0 --> Inner Frame -1
		driver.switchTo().frame(0);

		// Action
		driver.findElement(By.id("email")).sendKeys("Admin@gmail.com");

		// Switching to Parent Frame
		driver.switchTo().parentFrame();

		// Frame 0 --> Frame 0 --> Inner Frame-2
		driver.switchTo().frame(1);
		driver.findElement(By.id("password")).sendKeys("Admin@1234");

		// Switching to Parent Frame
		driver.switchTo().parentFrame();

		// Frame 0 --> Frame 0 --> Inner Frame-3
		driver.switchTo().frame(2);
		driver.findElement(By.id("confirm")).sendKeys("Admin@1234");

		// Switching to Parent Frame
		driver.switchTo().parentFrame();

		// Frame 0 --> Frame 0 --> Inner Frame-4
		driver.switchTo().frame(3);
		driver.findElement(By.id("submitButton")).click();
	}
}
