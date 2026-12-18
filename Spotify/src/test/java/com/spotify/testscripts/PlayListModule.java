package com.spotify.testscripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.spotify.generic.BaseClass;
import com.spotify.generic.UtilityClass;

public class PlayListModule extends BaseClass {
	public static void main(String[] args) throws InterruptedException {
		BaseClass.loginspotify();
		WebDriver driver=new ChromeDriver();
		driver.findElement(By.xpath("//button[@aria-label='Create']")).click();Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Playlist']")).click();
		driver.findElement(By.xpath("//h1[contains(text(),'My Playlist')]")).click();
		driver.findElement(By.xpath("//input[@data-testid='playlist-edit-details-name-input']")).sendKeys("meowsic time");
		driver.findElement(By.xpath("//*[@type='file']")).sendKeys("/spotify/src/test/resources/data/YOU.jpg");
		driver.findElement(By.xpath("//button[@data-testid='playlist-edit-details-save-button']")).click();Thread.sleep(2000);
		//UtilityClass u =new UtilityClass();
		Actions a = new Actions(driver);
		WebElement playlist = driver.findElement(By.xpath("(//span[text()='meowsic time'])[1]"));
		a.contextClick(playlist);
		driver.findElement(By.xpath("//span[text()='Delete']")).click();
		driver.findElement(By.xpath("//span[text()='Delete']")).click();
	}
}
