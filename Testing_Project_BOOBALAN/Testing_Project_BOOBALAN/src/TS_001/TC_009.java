package TS_001;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_009 extends setup {

    public static void main(String[] args) {
        TC_009 obj = new TC_009();
        obj.verifyCartNavigation();
    }

    // Test Case 009: Verify red cart icon navigation
    public void verifyCartNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate and click red cart icon
            WebElement cartIcon = driver.findElement(By.cssSelector(".fa-cart-shopping"));
            cartIcon.click();
            Thread.sleep(2000);

            // Verify URL
            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.toLowerCase().contains("cart")) {
                System.out.println("TEST 009 PASS: Cart icon navigated to cart page.");
            } else {
                System.out.println("TEST 009 FAIL: Cart icon did NOT navigate to cart page.");
                takeScreenshot("Cart_Navigation_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Cart_Link_Exception");
        } finally {
            browserClose();
        }
    }
}
