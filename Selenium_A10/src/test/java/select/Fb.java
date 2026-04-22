package select;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class Fb {
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://business.facebook.com/signup");
		
		WebElement day = driver.findElement(By.id("day"));
		
		System.out.println(day.getTagName());
		
		
		
		
//		WebElement month = driver.findElement(By.id("month"));
//		WebElement year = driver.findElement(By.id("year"));
//		
//		Select sel = new Select(day);
//		sel.selectByVisibleText("5");
//		sel.selectByVisibleText("7");
//		
//		
//		Select sel2= new Select(month);
//		sel2.selectByValue("10");
//		
//		Select sel3= new Select(year);
//		sel3.selectByIndex(24);
//		
//		System.out.println(sel.getFirstSelectedOption().getText());
//		List<WebElement> opt = sel.getAllSelectedOptions();
//		for (WebElement webElement : opt) {
//			System.out.println(webElement.getText());
//		}
		
		
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		File temp = ts.getScreenshotAs(OutputType.FILE);
//		File per = new File("./Screenshot/fb1.png");
//		FileHandler.copy(temp, per);
	}
}
