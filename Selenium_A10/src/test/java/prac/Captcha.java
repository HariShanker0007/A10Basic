package prac;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import net.sourceforge.tess4j.Tesseract;

public class Captcha {
	public static void main(String[] args) throws Throwable  {
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		driver.get("https://www.irctc.co.in/nget/profile/user-signup");	
//		WebElement captcha = driver.findElement(By.xpath("//img[@alt='Captcha Image here']"));
		driver.get("https://yonobusiness.sbi.bank.in/yonobusinesslogin");
		Thread.sleep(5000);
		WebElement captcha = driver.findElement(By.id("imageCaptcha"));
		File temp = captcha.getScreenshotAs(OutputType.FILE);
		File per = new File("./Screenshots/cap.png");
		FileHandler.copy(temp, per);
		
		Tesseract tess= new Tesseract();
		tess.setDatapath("C:\\Users\\Admin\\Downloads\\Tess4J-3.4.8-src\\Tess4J\\tessdata");
		String capText = tess.doOCR(per);
		String text = capText.replaceAll(" ","");
		System.out.println(text);
//		WebElement cTf = driver.findElement(By.id("captcha"));
		WebElement cTf = driver.findElement(By.id("Capchalogin"));
		cTf.sendKeys(text);
	}
}
