package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_005 extends setup {

    public static void main(String[] args) {
        TC_005 obj = new TC_005();
        obj.verifyCategoryNavigation();
    }

    // Test Case 005: Verify Category link navigation
    public void verifyCategoryNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate Category link
            WebElement categoryLink = driver.findElement(By.linkText("Category"));
            categoryLink.click();
            Thread.sleep(2000);

            // Validate URL after clicking
            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("category")) {
                System.out.println("TEST 005 PASS: Category link navigated correctly.");
            } else {
                System.out.println("TEST 005 FAIL: Category link did NOT navigate correctly.");
                takeScreenshot("Category_Navigation_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Category_Link_Exception");
        } finally {
            browserClose();
        }
    }
}
