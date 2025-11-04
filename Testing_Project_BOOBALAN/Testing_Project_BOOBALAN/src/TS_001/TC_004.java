package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_004 extends setup {

    public static void main(String[] args) {
        TC_004 obj = new TC_004();
        obj.verifyHomeLinkNavigation();
    }

    // Test Case 004: Verify clicking Home link navigates properly
    public void verifyHomeLinkNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate Home link
            WebElement homeLink = driver.findElement(By.linkText("Home"));
            homeLink.click();
            Thread.sleep(2000);

            // Validate URL after clicking
            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("home") || currentUrl.endsWith("/")) {
                System.out.println("TEST 004 PASS: Home link navigated correctly.");
            } else {
                System.out.println("TEST 004 FAIL: Home link did NOT navigate to homepage.");
                takeScreenshot("Home_Navigation_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Home_Link_Exception");
        } finally {
            browserClose();
        }
    }
}
