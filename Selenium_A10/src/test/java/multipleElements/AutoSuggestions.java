package multipleElements;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestions {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
		driver.get("http://106.51.76.227:85/QSpiders_Ess");
//		System.out.println(driver.getTitle());
		
		
		
		
		
		
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone");
//		List<WebElement> sugge = driver.findElements(By.xpath("//div[@role='row']"));
//		for (WebElement autosugg : sugge) {
//			System.out.println(autosugg.getText());
//		}
	}
}
