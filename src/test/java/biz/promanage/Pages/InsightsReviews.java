package biz.promanage.Pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import com.aventstack.extentreports.ExtentTest;

import biz.promanage.base.BasePage;
import biz.promanage.utils.PageLoad;

public class InsightsReviews extends BasePage {
	By INSIGHTS = By.xpath("//span[text()='Insights']//parent::a");

    // ---------- Dashboard (Insights > My Dashboard > Reviews card) ----------
    private By DASHBOARD_OVERALL_RATING = By.cssSelector(".insights-reviews .ratings-group .sk-h3");
    private By DASHBOARD_TOTAL_REVIEWS  = By.cssSelector(".insights-reviews .ratings-group .sk-h5.sk-font-bold");
    private By DASHBOARD_MONTH_REVIEWS  = By.xpath("//div[contains(@class,'insights-reviews')]//div[@class='last-rating']//small[contains(text(),'Reviews')]");
    private By View_Details             = By.xpath("//div[contains(@class,'insights-reviews')]//button[.//span[normalize-space()='View Details']]");

    // ---------- Insights > Reviews page (Summary card) ----------
    private By INSIGHTS_OVERALL_RATING  = By.cssSelector(".ratings-group .sk-h3");
    private By INSIGHTS_TOTAL_REVIEWS   = By.cssSelector(".ratings-group .sk-h5.sk-font-bold");
    private By INSIGHTS_MONTH_REVIEWS   = By.xpath("//div[@class='last-rating']//small[contains(text(),'Reviews')]");

    private String dashboardOverallRating;
    private String dashboardTotalReviews;
    private String dashboardMonthReviews;

    private String insightsOverallRating;
    private String insightsTotalReviews;
    private String insightsMonthReviews;

    public InsightsReviews(WebDriver driver, ExtentTest test) {
        super(driver, test);
    }

    public InsightsReviews clickInsights() {
        System.out.println("\nTo Validate InsightsReviews : ");

        System.out.println("\nClicked on Insights");
        waitForElementAndClick(INSIGHTS);
        PageLoad.pauseThreeSecs();

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500);");
        PageLoad.pauseThreeSecs();

        // Capture Dashboard values before navigation
        dashboardOverallRating = getOverallRating();
        dashboardTotalReviews  = getTotalReviews();
        dashboardMonthReviews  = getMonthReviews();

        // Navigate to Insights Reviews details
        clickViewDetails();
        PageLoad.pauseThreeSecs();

        // Capture Insights Reviews page values
        insightsOverallRating = getInsightsOverallRating();
        insightsTotalReviews  = getInsightsTotalReviews();
        insightsMonthReviews  = getInsightsMonthReviews();

        return this;
    }

    public InsightsReviews createInsightsReviews() {

        Assert.assertEquals(insightsOverallRating, dashboardOverallRating, "Overall Rating mismatch");

        Assert.assertEquals(insightsTotalReviews, dashboardTotalReviews, "Total Reviews mismatch");

        Assert.assertEquals(insightsMonthReviews, dashboardMonthReviews, "Current Month Reviews mismatch");

        System.out.println("All Dashboard and Insights review counts match.");

        return this;
    }

    // ---------- Actions ----------
    public InsightsReviews clickViewDetails() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", driver.findElement(View_Details));
        waitForElementAndClick(View_Details);
        System.out.println("Insights Reviews : Clicking View Details");
        takeScreenshot();
        return this;
    }

    // ---------- Dashboard getters ----------
    public String getOverallRating() {
        String value = driver.findElement(DASHBOARD_OVERALL_RATING).getText().trim();
        System.out.println("Dashboard Overall Rating: " + value);
        takeScreenshot();
        return value;
    }

    public String getTotalReviews() {
        String value = driver.findElement(DASHBOARD_TOTAL_REVIEWS).getText().trim();
        System.out.println("Dashboard Total Reviews: " + value);
        takeScreenshot();
        return value;
    }

    public String getMonthReviews() {
        String value = driver.findElement(DASHBOARD_MONTH_REVIEWS).getText().replaceAll("[^0-9]", "");
        System.out.println("Dashboard Month Reviews: " + value);
        takeScreenshot();
        return value;
    }

    // ---------- Insights Reviews page getters ----------
    public String getInsightsOverallRating() {
        String value = driver.findElement(INSIGHTS_OVERALL_RATING).getText().trim();
        System.out.println("Insights Overall Rating: " + value);
        takeScreenshot();
        return value;
    }

    public String getInsightsTotalReviews() {
        String value = driver.findElement(INSIGHTS_TOTAL_REVIEWS).getText().trim();
        System.out.println("Insights Total Reviews: " + value);
        takeScreenshot();
        return value;
    }

    public String getInsightsMonthReviews() {
        String value = driver.findElement(INSIGHTS_MONTH_REVIEWS).getText().replaceAll("[^0-9]", "");
        System.out.println("Insights Month Reviews: " + value);
        takeScreenshot();
        return value;
    }
}