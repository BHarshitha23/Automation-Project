package com.spotify.generic;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UtilityClass {
	
	public WebDriver driver;
	
	public UtilityClass(WebDriver driver) {
		this.driver=driver;//Initialize them from base class
	}
	
	public void contextClick(WebElement Elementaddress) {
		Actions s=new Actions(driver);
		s.contextClick(Elementaddress).perform();
	}
	
	public void scrollToElement(WebElement Element) {
		Actions s=new Actions(driver);
		s.scrollToElement(Element).perform();
	}
	public void dragAndDrop(WebElement source,WebElement target) {
		Actions s=new Actions(driver);
		s.dragAndDrop(source,target).perform();
	}
	public void scrolltoLast() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	public void scrolltoElementJS(WebElement Element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);",Element);
	}
	public void clickJS(WebElement Element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", Element);
	}
	public void selectDDusingIndex(WebElement Elementaddress,int indexvalue) {
		Select s=new Select(Elementaddress);
		s.selectByIndex(indexvalue);
	}
	public void switchToChildTab() {
	    Set<String> allTabs = driver.getWindowHandles();
	    for (String tab : allTabs) {
	        driver.switchTo().window(tab);
	    }
	}
	public void handleAlertPop(String text) {
		driver.switchTo().alert().sendKeys(text);
		driver.switchTo().alert().accept();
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
	public void contextClick(WebDriver driver,WebElement Elementaddress) {
		Actions s=new Actions(driver);
		s.contextClick(Elementaddress).perform();
	}

}