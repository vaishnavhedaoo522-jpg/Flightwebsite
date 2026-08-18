package Testcase;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObject.M1_SearchFlightObject;
import PageObject.M2_Flight_Result;
import PageObject.TestbaseClass;
import TestBase.BaseClass;

public class FlightSearchTest extends BaseClass {

	
		
	
	
	@Test
    public void searchFlight() throws InterruptedException {

        

       

        M1_SearchFlightObject flight = new M1_SearchFlightObject(driver);
   
        Thread.sleep(4000);
        flight.verifyRoundTrip();
        Thread.sleep(4000);// Origin
        flight.enterOrigin("New");
        Thread.sleep(2000);
        // Destination
        flight.enterDestination("Londan");
        Thread.sleep(2000);
        
        
        flight.Departuretextbox();
        Thread.sleep(2000);
        flight.returndate();
        
     
        Thread.sleep(2000);
        flight.passangerbox1();
        flight.searchButton1();
        

        
        M2_Flight_Result flight1= new M2_Flight_Result(driver);
        Thread.sleep(2000);
        
        flight1.countflight();
        
        
       
        

}}
