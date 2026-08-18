package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class TestbaseClass {

	WebDriver driver;
	
    public TestbaseClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }
}
	

