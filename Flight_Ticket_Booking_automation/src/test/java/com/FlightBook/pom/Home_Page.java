package com.FlightBook.pom;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class Home_Page {
	WebDriver driver;
	
	public Home_Page(WebDriver driver) {
		this.driver = driver;
	}
	
	By close = By.xpath("//span[@class=\"commonModal__close\"]");
	By roundtripbtn = By.xpath("//li[@data-cy=\"roundTrip\"]");
	By sourceCity = By.id("fromCity");
	By sourceSearchBox = By.xpath("//input[@aria-controls=\"react-autowhatever-1\"]");
	By destinationCity = By.id("toCity");
	By destinationSearchBox = By.xpath("//input[@aria-controls=\"react-autowhatever-1\"]");
	By searchBtn = By.xpath("//a[@class=\"primaryBtn font24 latoBold widgetSearchBtn \"]");
	
	//Action Method
	public void Close_Popup() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(close).click();
		Thread.sleep(2000);
	}
	
	public void clickRoundTripBtn() throws InterruptedException {
		driver.findElement(roundtripbtn).click();
		Thread.sleep(3000);
	}
	
	public void emterSourceCity(String fromCity) throws InterruptedException {
		driver.findElement(sourceCity).click();
		Thread.sleep(2000);
		driver.findElement(sourceSearchBox).sendKeys(fromCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='revampedCityName']")).click();
	}
	
	public void emterDestinationCity(String toCity) throws InterruptedException {
		driver.findElement(destinationCity).click();
		Thread.sleep(2000);
		driver.findElement(destinationSearchBox).sendKeys(toCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@class='revampedCityName']")).click();
		Thread.sleep(2000);
	}
	
	public void selectDepartureDate() throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy()","");
		driver.findElement(By.xpath("//div[@aria-label=\"Sun May 24 2026\"]")).click();
		Thread.sleep(2000);
	} 
	
	public void selectReturnDate() throws InterruptedException {
		driver.findElement(By.xpath("//div[@aria-label=\"Wed May 27 2026\"]")).click();
		Thread.sleep(2000);
	}
	
	public void clickSearchBtn() {
		driver.findElement(searchBtn).click();
	}

}
