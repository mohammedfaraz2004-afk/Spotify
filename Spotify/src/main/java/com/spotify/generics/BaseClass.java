//package com.spotify.generics;
//import java.io.IOException;
//import java.time.Duration;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.AfterTest;
//import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.BeforeTest;
//import com.spotify.pages.LoginPage;
//import com.spotify.pages.OTPpage;
//import com.spotify.pages.PasswordPage;
//import com.spotify.pages.PlayListPage;
//import com.spotify.pages.WelcomePage;
//
//public class BaseClass {
//	public static WebDriver driver;
//	public static LoginPage lp;
//	public static OTPpage otppage;
//	public static PasswordPage pwdpage;
//	public static WelcomePage wp;
//	public static PlayListPage plp;
//	public static FileUtility futil;
//	
//	public void initializePageClass(WebDriver driver)
//	{
//		wp=new WelcomePage(driver);
//		lp=new LoginPage(driver);
//		otppage=new OTPpage(driver);
//		pwdpage=new PasswordPage(driver);
//		plp=new PlayListPage(driver);
//		futil=new FileUtility();
//	}
//	
//@BeforeMethod
//public void setUp() throws IOException
//{
//	driver=new ChromeDriver();
//	initializePageClass(driver);
//	driver.manage().window().maximize();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
//	String urL=futil.getPropertyData("url");
//	driver.get("url");
//	wp.setLogin();
//	String email=futil.getPropertyData("email");
//	lp.setEmail("email");
//	otppage.getPassword();
//	wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'password')]")));
//	String pass=futil.getPropertyData("pwd");
//	pwdpage.setPwd(pass);
//	}
//
//
//@AfterMethod
//public void tearDown()
//{
//	driver.findElement(By.xpath("//*[@aria-label=\"Chandan\"]")).click();
//	driver.findElement(By.xpath("//*[text()='Log out']")).click();
//	driver.quit();
//}
//}
//	





package com.spotify.generics;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.spotify.pages.LoginPage;
import com.spotify.pages.OTPpage;
import com.spotify.pages.PasswordPage;
import com.spotify.pages.PlayListPage;
import com.spotify.pages.WelcomePage;

public class BaseClass {
	public static WebDriver driver;
	public static LoginPage lp;
	public static OTPpage otppage;
	public static PasswordPage pwdpage;
	public static WelcomePage wp;
	public static PlayListPage plp;
	public static FileUtility futil;

	public void initializePageClass(WebDriver driver) {
		wp = new WelcomePage(driver);
		lp = new LoginPage(driver);
		otppage = new OTPpage(driver);
		pwdpage = new PasswordPage(driver);
		plp = new PlayListPage(driver);
		futil = new FileUtility();
	}

	@BeforeMethod
	public void setUp() throws IOException {
		driver = new ChromeDriver();
		initializePageClass(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		String url = futil.getPropertyData("url");
		driver.get(url);
		wp.setLogin();
		String email = futil.getPropertyData("un");
		lp.setEmail(email);
		otppage.getPassword();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'password')]")));
		String pass = futil.getPropertyData("pwd");
		pwdpage.setPwd(pass);
	}

	@AfterMethod
	public void tearDown() {
		driver.findElement(By.xpath("//*[@aria-label='Chandan']")).click();
		driver.findElement(By.xpath("//*[text()='Log out']")).click();
		driver.quit();
	}
}

