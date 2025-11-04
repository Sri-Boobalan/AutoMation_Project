package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
import Setup_Browser.setup;

import java.util.List;

public class TC_015 extends setup {

    public static void main(String[] args) {
        TC_015 obj = new TC_015();
        obj.verifyTabNavigationNavbar();
    }

    // Test Case 015: Verify tab navigation across navbar elements
    public void verifyTabNavigationNavbar() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Focus on body first
            driver.findElement(By.tagName("body")).click();

            // Get all nav elements
            List<WebElement> navItems = driver.findElements(By.cssSelector("nav ul li a"));

            boolean focusMoving = true;
            WebElement previousActive = null;

            // Press TAB for each element
            for (int i = 0; i < navItems.size(); i++) {
                driver.switchTo().activeElement().sendKeys(Keys.TAB);
                Thread.sleep(500);

                WebElement active = driver.switchTo().activeElement();

                if (previousActive != null && active.equals(previousActive)) {
                    focusMoving = false;
                    break;
                }

                previousActive = active;
            }

            if (focusMoving) {
                System.out.println("TEST 015 PASS: Tab navigation works properly between navbar elements.");
            } else {
                System.out.println("TEST 015 FAIL: Focus stuck or not moving logically.");
                takeScreenshot("Tab_Navigation_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Tab_Navigation_Exception");
        } finally {
            browserClose();
        }
    }
}
