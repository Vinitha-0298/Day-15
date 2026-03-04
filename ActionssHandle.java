package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionssHandle {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.globalsqa.com/");
		driver.manage().window().maximize();
		WebElement freeEbooks = driver.findElement(By.id("menu-item-7128"));
	    WebElement machineLearning = driver.findElement(By.id("menu-item-7132"));
	    Actions mouseHover = new Actions(driver);
	    mouseHover.moveToElement(freeEbooks).perform();
	    mouseHover.click(machineLearning).perform();
	    driver.quit();
	}

}
