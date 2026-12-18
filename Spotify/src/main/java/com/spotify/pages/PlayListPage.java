package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlayListPage {
	@FindBy(xpath = "//span[text()='Add']")
	private WebElement addSongButton;

	@FindBy(xpath = "//input[@Placeholder='Search']")
	private WebElement searchSongTextbox;

	@FindBy(xpath = "((//span[contains(text(),'Aeroplane')])[1]/following::button")
	private WebElement addFirstSongToPlaylistBtn;

	@FindBy(xpath = "//*[contains(text(),'Added to')]")
	private WebElement addToPlaylistMsg;

	public PlayListPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	public void addSongToPlaylist() {
		addSongButton.click();
		}
	public void searchSongForPlaylist(String songName) {
		searchSongTextbox.sendKeys(songName);
		}
	public void addFirstSong() {
		addFirstSongToPlaylistBtn.click();
		}
	public String getAddedToPlaylistmsg() {
		return addToPlaylistMsg.getText();
	}
}
