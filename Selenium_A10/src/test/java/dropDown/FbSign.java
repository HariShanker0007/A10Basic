package dropDown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FbSign {
	public static void main(String[] args) throws Throwable {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://business.facebook.com/signup");
		
		
		//1st
		WebElement day = driver.findElement(By.id("day"));
		
		//2nd
		Select sel1= new Select(day);
		
		//3rd
		sel1.selectByVisibleText("14");
		Thread.sleep(2000);
		sel1.selectByContainsVisibleText("16");
		Thread.sleep(1000);
		System.out.println(sel1.getFirstSelectedOption().getText());
//		Thread.sleep(1000);
//		List<WebElement> allSelOpt = sel1.getAllSelectedOptions();
//		for (WebElement webElement : allSelOpt) {
//			System.out.println(webElement.getText());
//		}
//		
//		
//		WebElement month = driver.findElement(By.id("month"));
//		
//		Select sel2= new Select(month);
//		sel2.selectByValue("3");
//		
//		WebElement year = driver.findElement(By.id("year"));
//		Select sel3 = new Select(year);
//		sel3.selectByIndex(6);
//		
//		Thread.sleep(2000);
//		
//		
////		List<WebElement> options = sel2.getOptions();
////		for (WebElement webElement : options) {
////			System.out.println(webElement.getText());
////		}
//		
		
		
		
	}
}
