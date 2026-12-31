package biz.promanage.Pages;

import biz.promanage.base.BasePage;
import biz.promanage.utils.PageLoad;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class ReviewAutomation extends BasePage {
	private final By settings = By.xpath("//span[text()='Settings']/parent::a[1]");
	private final By Review_Automation = By.xpath("(((//div[@class='sk-tab-menu'])[3]//ul)[4]//li)[2]");
	private final By Create_Rule = By.xpath("(//button [@class='sk-button sk-primary'])[15]");
	private final By Enter_The_Rule_Name = By.xpath("//div[@class='sk-text-field sk-large']//input");
	private final By Select_location_Dropdown = By.xpath("(//div[@class='sk-event-group'])[7]//span");
	private final By Search_State = By.cssSelector(".filter-padding .sk-input");
	private final By SELECT_STATE = By.cssSelector(".location-filter-list .sk-check-label");
	private final By APPLY_BUTTON = By.xpath("((//div[contains(@class,'sk-flex-align-center')]//button[2]))[3]");
	private final By With_Review_Text = By.xpath("((//div[@class='sk-radio-group'])[2]//label)[3]");
	private final By All = By.xpath("((//div[@class='sk-radio-group'])[1]//label)[1]");
	private final By Review_Rating = By.xpath("((//div[@class='filter-detail'])[1]//li)[5]");
	private final By Review_Rating_Four = By.xpath("((//div[@class='filter-detail'])[1]//li)[4]");
	private final By Select_Ai = By.xpath("(//button[@class='sk-button sk-small sk-primary'])[7]");
	private final By Save = By.xpath("//div[contains(@class,'sk-panel-inner')][.//div[normalize-space()='Select Attributes']]//button[.//span[normalize-space()='Save']]");
	private final By Save1 = By.xpath("((//div[@class='sk-panel-footer'])[7]//button)[2]");
	private final By Save2 = By.cssSelector("div.sk-panel.sk-show div.sk-panel-footer button.sk-primary");
	
	
	private final By Elipses = By.xpath("(//div[@class='sk-surface review-accordion sk-gutter-base'])[1]//button");
	private final By Edit = By.xpath("(//ul[@class='sk-overflow-list sk-show']//li)[1]");
	private final By Delete = By.xpath("(//ul[@class='sk-overflow-list sk-show']//li)[2]");
	private final By Short_By = By.xpath("(//div[@class='sk-event-group'])[6]//span");
	private final By Ai_Based = By.xpath("(//div[@class='sk-overflow-list sk-show']//li)[1]");
	private final By Signature = By.xpath("((//div[@class='sk-chipset'])[7]//div)[1]");
	private final By Ok = By.xpath("((//div[@class='sk-dialog-inner'])[2]//button)[2]");
	private final By Signature1 = By.xpath("(//div[@class='template-filter']//b)[3]");
	
	
	
	
	
	
	
	
	
    String RuleName = "Sample Testing";
    String state = "Tamil Nadu";
   
   	
    
    public ReviewAutomation(WebDriver driver, ExtentTest test) {
        super(driver, test);
    }

    public ReviewAutomation load() {
    	System.out.println("\nTo Create Review Automation : ");
		System.out.println("\nsettings Page loaded");
        logInfo("Loading settings Page");
        load("/app/settings");
        waitForPageLoaderToDisappear();
        takeScreenshot();
        return this;
    }
    public ReviewAutomation clickReviewAutomation() {
    	JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
    	PageLoad.pauseOneSec();
    	scroll(Review_Automation); 
        waitForElementAndClick(Review_Automation);
        System.out.println("Review Automation: Clicking Review Automation");
        takeScreenshot();
        return this;
    }
    
    
    public ReviewAutomation clickCreateRule() {
    	 PageLoad.pause();
        waitForElementAndClick(Create_Rule);
        System.out.println("Review Automation : Clicking Create Rule");
        takeScreenshot();
        return this;
    }
    public ReviewAutomation clickRuleName() {
        waitForElementAndClick(Enter_The_Rule_Name);
        System.out.println("Search box: Entering value in state search box successfully");
        sendDelayedKeys(driver.findElement(By.xpath("//div[@class='sk-text-field sk-large']//input")), RuleName);
        PageLoad.pauseOneSec();
        takeScreenshot();
        return this;
    }
    
    public ReviewAutomation clickSelectLocation() {
        waitForElementAndClick(Select_location_Dropdown);
        System.out.println("Select dropdown successfully");
        PageLoad.pauseOneSec();
        sendDelayedKeys(driver.findElement(By.cssSelector(".filter-padding .sk-input")), state);
        wait.until(ExpectedConditions.elementToBeClickable(SELECT_STATE)).click();
        System.out.println("Select State: Selecting value from state dropdown successfully");
        PageLoad.pauseOneSec();
        takeScreenshot();
        PageLoad.pauseOneSec();
        wait.until(ExpectedConditions.elementToBeClickable(APPLY_BUTTON)).click();
        System.out.println("Apply: Clicking Apply button successfully");
        return this;
    }
    public ReviewAutomation clickReviewType() {
   	   PageLoad.pause();
       waitForElementAndClick(With_Review_Text);
       System.out.println("Review Type : Clicking  with review text selected successfully");
       takeScreenshot();
       PageLoad.pauseThreeSecs();
       waitForElementAndClick(Review_Rating);
       System.out.println("Rating : Clicking  Five star rating successfully");
       takeScreenshot();
       JavascriptExecutor js = (JavascriptExecutor) driver;
       js.executeScript("window.scrollBy(0, 500);");
       scroll(Select_Ai);
       waitForElementAndClick(Select_Ai);
       System.out.println("Select AI : Clicking Select AI successfully");
       takeScreenshot();
       scroll(Signature);
       waitForElementAndClick(Signature);
       System.out.println("Signature : Clicking Signature successfully");
       takeScreenshot();
       PageLoad.pauseThreeSecs();
       waitForElementAndClick(Save);
       System.out.println("Save : Save successfully");
       takeScreenshot();
       PageLoad.pauseThreeSecs();
       waitForElementAndClick(Save1);
       System.out.println("Save : Save successfully");
       takeScreenshot();
       return this;
   }
        
    public ReviewAutomation clickEdit() {
		
		  driver.navigate().refresh(); 
		  clickReviewAutomation();
		 
    	waitForElementAndClick(Short_By);
    	PageLoad.pause();
    	waitForElementAndClick(Ai_Based);
    	PageLoad.pauseThreeSecs();
         waitForElementAndClick(Elipses);
         System.out.println("Elipses : Elipses clicked successfully");
         takeScreenshot();
         waitForElementAndClick(Edit);
         System.out.println("Edit : Edit clicked successfully");
         takeScreenshot();
         PageLoad.pauseThreeSecs();
         waitForElementAndClick(Review_Rating_Four);
         System.out.println("Rating : Clicking  four star rating successfully");
         takeScreenshot();
         PageLoad.pauseThreeSecs();
         waitForElementAndClick(All);
         System.out.println("Rating : All clicked successfully");
         takeScreenshot();
         scroll(Signature1);
         waitForElementAndClick(Save2);
         System.out.println("Save : Save successfully");
         takeScreenshot();
         
         return this; 
    }
    
    public ReviewAutomation clickDelete() {
    	PageLoad.pauseThreeSecs();
    	 waitForElementAndClick(Elipses);
         System.out.println("Elipses : Elipses clicked successfully");
         takeScreenshot();
         waitForElementAndClick(Delete);
         System.out.println("Delete : Deleted successfully");
         PageLoad.pause();
         waitForElementAndClick(Ok);
         System.out.println("Ok : Ok clicked successfully");
         takeScreenshot();
         PageLoad.pause();
		return this;
    	
    }
    
 // Get latest rule name
    public String getLatestRuleName() {
 
        By latestRule = By.xpath("(//div[contains(@class,'rule-widget')]//h5)[1]");
 
        waitForElementToBeVisible(latestRule);
 
        String ruleName = driver.findElement(latestRule).getText().trim();
 
        System.out.println("Latest Rule : " + ruleName);
 
        return ruleName;
    }
    
// Convert V2 -> V1
    public String getPreviousRuleName(String latestRuleName) {
 
        String previousRule = latestRuleName.replace("-V2", "-V1");
 
        System.out.println("Previous Rule : " + previousRule);
 
        return previousRule;
    }
    
	
    
    public boolean isPreviousRuleStopped() {
 
        By stoppedBadge = By.xpath("//span[normalize-space()='Stopped']");
 
        List<WebElement> stoppedList = driver.findElements(stoppedBadge);
 
        System.out.println("Stopped badge count : " + stoppedList.size());
 
        return stoppedList.size() > 0;
    }

}
