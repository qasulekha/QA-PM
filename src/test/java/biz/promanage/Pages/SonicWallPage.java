package biz.promanage.Pages;

import biz.promanage.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;


public class SonicWallPage extends BasePage {

	
	
	  private By loginBackButton =
	            By.xpath("//button[@type='button']");

	    private By username =
	            By.xpath("//input[@name='username']");

	    private By password =
	            By.xpath("//input[@name='password']");

	    private By loginButton =
	            By.xpath("//*[normalize-space(text())='LOG IN']");

	    private By logoutMessage =
	            By.xpath("//div[@class='login-ftr-logout__line sw-typo-heading-4']");
	    
	    private By continueButton = By.xpath("//button[contains(.,'Continue')]");


	    public SonicWallPage(WebDriver driver, ExtentTest test) {
	        super(driver, test);
	    }


	    

public void login(String userName, String passwordValue) {

    type(username, userName);
    type(password, passwordValue);

    waitForElementAndClick(loginButton);
    logInfo("SonicWall login button clicked.");

    // Click Continue if the confirmation page appears
    try {
        wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .elementToBeClickable(continueButton)
        ).click();

        logInfo("Continue button clicked.");

    } catch (org.openqa.selenium.TimeoutException e) {
        logInfo("Continue button was not displayed.");
    }

    
}

}
	
	
	
	
	
	
	
	
	

