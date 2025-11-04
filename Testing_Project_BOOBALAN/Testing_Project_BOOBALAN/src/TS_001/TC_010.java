package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import Setup_Browser.setup;

public class TC_010 extends setup {

    public static void main(String[] args) {
        TC_010 obj = new TC_010();
        obj.verifyHamburgerIconAppearsOnResize();
    }

    // Test Case 010: Verify hamburger menu visibility behavior
    public void verifyHamburgerIconAppearsOnResize() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Check if hamburger icon is visible before resizing (should NOT be)
            boolean beforeResize = driver.findElements(By.cssSelector(".fa-bars")).size() > 0;

            // Resize window to mobile dimensions (like 375x700)
            driver.manage().window().setSize(new Dimension(375, 700));
            Thread.sleep(2000);

            // Check after resizing
            boolean afterResize = driver.findElements(By.cssSelector(".fa-bars")).size() > 0;

            if (!beforeResize && afterResize) {
                System.out.println("TEST 010 PASS: Hamburger icon appears correctly on mobile width.");
            } else {
                System.out.println("TEST 010 FAIL: Hamburger icon behavior is incorrect.");
                takeScreenshot("Hamburger_Icon_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Hamburger_Exception");
        } finally {
            browserClose();
        }
    }
}
