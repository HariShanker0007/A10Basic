package keys;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Insta {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.instagram.com/");
		WebElement nameTf = driver.findElement(By.name("email"));
		nameTf.sendKeys("_hari07", Keys.CONTROL + "a");
		nameTf.sendKeys(Keys.CONTROL + "c");
		nameTf.sendKeys(Keys.TAB, Keys.CONTROL + "v", Keys.TAB, Keys.ENTER);
		driver.switchTo().parentFrame();
		
		
	}
}
