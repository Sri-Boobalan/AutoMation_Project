package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_007 extends setup {

    public static void main(String[] args) {
        TC_007 obj = new TC_007();
        obj.verifyAboutNavigation();
    }

    // Test Case 007: Verify About link navigation
    public void verifyAboutNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate About link
            WebElement aboutLink = driver.findElement(By.linkText("About"));
            aboutLink.click();
            Thread.sleep(2000);

            // Validate URL after clicking
            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.toLowerCase().contains("about")) {
                System.out.println("TEST 007 PASS: About link navigated correctly.");
            } else {
                System.out.println("TEST 007 FAIL: About link did NOT navigate correctly.");
                takeScreenshot("About_Navigation_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("About_Link_Exception");
        } finally {
            browserClose();
        }
    }
}
