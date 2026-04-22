package prac;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.Tesseract;

public class SBICaptcha {
	public static void main(String[] args) throws Throwable {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@class='ng-tns-c2785778308-3 icon-cancel']")).click();
		WebElement captcha = driver.findElement(By.id("imageCaptcha"));
		Thread.sleep(2000);
		File temp = captcha.getScreenshotAs(OutputType.FILE);
		File per = new File("./Screenshots/SBIcap.png");
		FileHandler.copy(temp, per);
		
		Tesseract tess= new Tesseract();
		tess.setDatapath("C:\\Users\\Admin\\Downloads\\Tess4J-3.4.8-src\\Tess4J\\tessdata");
		String capText = tess.doOCR(per);
		String text = capText.replaceAll(" ","");
		System.out.println(text);
		WebElement cTf = driver.findElement(By.id("Capchalogin"));
		cTf.sendKeys(text);
	}
}
