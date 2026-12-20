package com.spotify.generics;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
/**
  * It is a generic class which contains reusable methods
 * Here we create methods for repeatedly performed actions
 */
public class Utility {
public WebDriver driver;//Copy of driver
public Utility(WebDriver driver) {
	this.driver=driver;//Initialize them from base class
}
public void rightClick(WebElement element) {
	Actions a=new Actions(driver);
	a.contextClick(element).perform();
}

public void handleAlert() {
	driver.switchTo().alert().accept();
}
public void switchToFrame(int index) {
	driver.switchTo().frame(index);
}
public void switchToFrame(String id) {
	driver.switchTo().frame(id);
}

public void switchToFrame(WebElement frameAddress) {
	driver.switchTo().frame(frameAddress);
}

public void goToPreviousFrame() {
	driver.switchTo().parentFrame();
}
public void selectoption(int index,WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	s.selectByIndex(index);
}
public void selectoption(String visibleText,WebElement dropdownEle) {
	Select s=new Select(dropdownEle);
	s.selectByVisibleText(visibleText);
}
public void maximize() {
	driver.manage().window().maximize();
}
public void minimize() {
	driver.manage().window().minimize();
}
public void waitUntilElementIsClickable(WebElement element) {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.elementToBeClickable(element));
}
public void scrollUntilElement(WebElement element) {
	Actions a=new Actions(driver);
	a.scrollToElement(element).perform();
}
public void elementScreenshot(WebElement element,String name) throws IOException {
 File src = element.getScreenshotAs(OutputType.FILE);
File dest=new File("./elementscreenshot/"+name+".png");
FileHandler.copy(src, dest);
}
public void verifyText(WebElement element,String expectedText) {
String actualtext = element.getText();
Assert.assertEquals(actualtext, expectedText);
}
public void verifyUrl(String partialUrl) {
String actualurl = driver.getCurrentUrl();
boolean result = actualurl.contains(partialUrl);
Assert.assertTrue(result);
}

}
