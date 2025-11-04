package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_020 extends setup {

    public static void main(String[] args) {
        TC_020 obj = new TC_020();
        obj.verifyShopNowButtonDisplayed();
    }

    // Test Case 020: Check if the "Shop Now" button is displayed
    public void verifyShopNowButtonDisplayed() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate the Shop Now button (update locator if needed)
            WebElement shopNowBtn = driver.findElement(By.xpath("//button[contains(text(),'Shop Now') or contains(text(),'SHOP NOW')]"));

            if (shopNowBtn.isDisplayed()) {
                System.out.println("TEST 020 PASS: 'Shop Now' button is visible and styled.");
            } else {
                System.out.println("TEST 020 FAIL: 'Shop Now' button is NOT visible.");
                takeScreenshot("ShopNow_Not_Visible");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ShopNow_Exception");
        } finally {
            browserClose();
        }
    }
}
