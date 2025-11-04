package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_013 extends setup {

    public static void main(String[] args) {
        TC_013 obj = new TC_013();
        obj.verifyActiveLinkHighlight();
    }

    // Test Case 013: Verify active page link is highlighted
    public void verifyActiveLinkHighlight() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Get all navbar links
            List<WebElement> navLinks = driver.findElements(By.cssSelector("nav ul li a"));

            boolean foundActive = false;

            // Loop through links and check highlight
            for (WebElement link : navLinks) {
                String className = link.getAttribute("class");
                if (className.contains("active") || className.contains("current")) {
                    foundActive = true;
                    System.out.println("TEST 013 PASS: Active page link is highlighted properly.");
                    break;
                }
            }

            if (!foundActive) {
                System.out.println("TEST 013 FAIL: Active page link is NOT highlighted.");
                takeScreenshot("Active_Link_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Active_Link_Exception");
        } finally {
            browserClose();
        }
    }
}
