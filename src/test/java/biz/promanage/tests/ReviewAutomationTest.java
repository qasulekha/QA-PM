package biz.promanage.tests;

import biz.promanage.Pages.Customer;
import biz.promanage.Pages.InsightsReviews;
import biz.promanage.Pages.LoginPage;
import biz.promanage.Pages.ReviewAutomation;
import biz.promanage.Pages.TicketAutomation;
import biz.promanage.base.BaseTest;
 
import org.testng.Assert;
import org.testng.annotations.Test;
 
 
 
import java.io.IOException;
 
public class ReviewAutomationTest extends BaseTest {
 
 
	
 
	@Test
	public void createReviewAutomation() throws Exception {
 
	    new LoginPage(getDriver(), test).login(GetUserLoginCred());
 
	    if (new Customer(getDriver(), test).changeCustomer("ProManage")) {
 
	    	ReviewAutomation reviewAutomationTest = new ReviewAutomation(getDriver(), test);
 
	    	reviewAutomationTest.load()
	                .clickReviewAutomation()
	                .clickCreateRule()
	                .clickRuleName()
	                .clickSelectLocation()
	                .clickReviewType()
	                .clickEdit()
	                .clickDelete()
	                
	                ;
 
					
					  //String latestRule = page.getLatestRuleName();
					 
					//  String previousRule = page.getPreviousRuleName(latestRule);
					 
 
					/*
					 * Assert.assertTrue( page.isPreviousRuleStopped(),
					 * "Previous rule should be marked as Stopped.");
					 */
	    }
	}
}