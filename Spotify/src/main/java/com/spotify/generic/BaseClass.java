package com.spotify.generic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass {
	public static void loginspotify() throws InterruptedException {
    	ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get("https://open.spotify.com");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Log in']")).click();Thread.sleep(1000);
		driver.findElement(By.id("username")).sendKeys("harshithabandari1357@gmail.com");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Continue']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Log in with a password']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("deva123321@");Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Log in']")).click();Thread.sleep(120000);
		
	}
}

