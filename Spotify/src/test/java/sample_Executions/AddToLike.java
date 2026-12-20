package sample_Executions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddToLike {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://open.spotify.com");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("Chandan18@email.com");
		driver.findElement(By.xpath("//*[text()=\"Continue\"]")).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[contains(text(),'password')]")));
		driver.findElement(By.xpath("//a[contains(text(),'password')]")).click();
		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("Chandan@123");
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='search']")));
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Tere Liye");
		driver.findElement(By.xpath("//*[@aria-label='Play Tere Liye by Atif Aslam, Shreya Ghoshal, Sachin Gupta, Sameer Anjaan']")).click();
		driver.findElement(By.xpath("//*[@aria-label=\"Chandan\"]")).click();
		driver.findElement(By.xpath("//*[text()='Log out']")).click();
		driver.quit();
	}
} 
