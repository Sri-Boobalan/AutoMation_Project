package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import Setup_Browser.setup;

public class TC_025 extends setup {

    public static void main(String[] args) {
        TC_025 obj = new TC_025();
        obj.verifyShopNowHoverEffect();
    }

    // Test Case 025: Verify hover effect on "Shop Now" button
    public void verifyShopNowHoverEffect() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate the Shop Now button
            WebElement shopNowBtn = driver.findElement(By.xpath("//button[contains(text(),'Shop Now')]"));

            // Get initial CSS property (background color)
            String beforeHover = shopNowBtn.getCssValue("background-color");

            // Perform hover action
            Actions action = new Actions(driver);
            action.moveToElement(shopNowBtn).perform();
            Thread.sleep(2000);

            // Get CSS property after hover
            String afterHover = shopNowBtn.getCssValue("background-color");

            if (!beforeHover.equals(afterHover)) {
                System.out.println("TEST 025 PASS: Hover effect applied successfully.");
            } else {
                System.out.println("TEST 025 FAIL: Hover effect did not apply.");
                takeScreenshot("ShopNow_Hover_Failed");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ShopNow_Hover_Failed_Exception");
        } finally {
            browserClose();
        }
    }
}
