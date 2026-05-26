package com.FlightBook.test_case;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.FlightBook.pom.Home_Page;

public class Test_Cases {
	WebDriver driver;
	
	@BeforeTest
	public void LaunchChrome() {
		driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void searchFlightTicket() throws InterruptedException {
		Home_Page homepage = new Home_Page(driver);
		homepage.Close_Popup();
		homepage.clickRoundTripBtn();
		homepage.emterSourceCity("Pune");
		homepage.emterDestinationCity("Bengaluru");
		homepage.selectDepartureDate();
		homepage.selectReturnDate();
		homepage.clickSearchBtn();
	}
	
//	@AfterTest
//	public void Close_Browser() {
//		driver.close();
//	}

}
