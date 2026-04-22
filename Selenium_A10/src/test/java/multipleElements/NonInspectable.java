package multipleElements;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class NonInspectable {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("mobiles");
		List<WebElement> sugge = driver.findElements(By.xpath("//li[@class='Swx5kP']"));
		for (WebElement autosugg : sugge) {
			System.out.println(autosugg.getText());
		}
	
//		//	TakesScreenshot ts=(TakesScreenshot)driver;
//			File temp = ts.getScreenshotAs(OutputType.FILE);
//			File perm = new File("./Screenshot/flipHome.png");
//			FileHandler.copy(temp, perm);
	}
}
