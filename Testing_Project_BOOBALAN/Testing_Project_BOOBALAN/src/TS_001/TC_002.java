package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_002 extends setup {

    public static void main(String[] args) {
        TC_002 obj = new TC_002();
        obj.verifyNavbarVisible();
    }

    // Test Case 002: Verify that the navbar is visible on page load
    public void verifyNavbarVisible() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Identify Navbar
            WebElement navbar = driver.findElement(By.tagName("nav"));

            if (navbar.isDisplayed()) {
                System.out.println("TEST 002 PASS: Navbar is visible on page load.");
            } else {
                System.out.println("TEST 002 FAIL: Navbar is not visible on page load.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Navbar_Visibility_Failed");
        } finally {
            browserClose();
        }
    }
}
