package com.spotify.testscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicClass {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://open.spotify.com/");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Log in']")).click();Thread.sleep(1000);
		driver.findElement(By.id("username")).sendKeys("pradeep.b00700@gmail.com");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Continue']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Log in with a password']")).click();Thread.sleep(1000);
		driver.findElement(By.id("password")).sendKeys("Pradeep@pr7");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Log in']")).click();Thread.sleep(1000);
		WebElement searchtext = driver.findElement(By.xpath("//input[@data-testid='search-input']"));
		searchtext.click();Thread.sleep(1000);
		searchtext.sendKeys("Shape of you",Keys.ENTER);Thread.sleep(1000);
		driver.findElement(By.xpath("//button[@aria-label='Add to playlist']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("(//span[text()='English Songs'])[2]/../../../div[2]")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Done']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='P']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//*[text()='Log out']")).click();Thread.sleep(1000);
	}

}
