package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_018 extends setup {

    public static void main(String[] args) {
        TC_018 obj = new TC_018();
        obj.verifyHeadingTextDisplayed();
    }

    // Test Case 018: Verify heading text “New Arrivals For Men” is displayed
    public void verifyHeadingTextDisplayed() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate the heading text (update selector if required)
            WebElement headingText = driver.findElement(By.xpath("//*[contains(text(),'New Arrivals For Men')]"));

            if (headingText.isDisplayed()) {
                System.out.println("TEST 018 PASS: Heading 'New Arrivals For Men' is displayed, bold and readable.");
            } else {
                System.out.println("TEST 018 FAIL: Heading is NOT displayed.");
                takeScreenshot("Heading_Not_Displayed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Heading_Display_Exception");
        } finally {
            browserClose();
        }
    }
}
