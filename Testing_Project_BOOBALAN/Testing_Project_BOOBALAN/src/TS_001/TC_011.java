package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_011 extends setup {

    public static void main(String[] args) {
        TC_011 obj = new TC_011();
        obj.verifyHamburgerMenuOptionsAppear();
    }

    // Test Case 011: Verify hamburger menu options appear on click
    public void verifyHamburgerMenuOptionsAppear() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Click on the hamburger icon
            WebElement hamburger = driver.findElement(By.cssSelector(".fa-bars"));
            hamburger.click();
            Thread.sleep(1500);

            // Check navigation menu visibility after click
            boolean menuVisible = driver.findElements(By.cssSelector(".nav-menu.active")).size() > 0;

            if (menuVisible) {
                System.out.println("TEST 011 PASS: Menu options appear after clicking hamburger.");
            } else {
                System.out.println("TEST 011 FAIL: Menu options did NOT appear after clicking hamburger.");
                takeScreenshot("Hamburger_Menu_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Hamburger_Exception");
        } finally {
            browserClose();
        }
    }
}
