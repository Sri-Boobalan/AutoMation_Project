package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_022 extends setup {

    public static void main(String[] args) {
        TC_022 obj = new TC_022();
        obj.verifyShopNowButtonNavigation();
    }

    // Test Case 022: Verify "Shop Now" navigation functionality
    public void verifyShopNowButtonNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate and click the Shop Now button
            WebElement shopNowBtn = driver.findElement(By.xpath("//a[contains(text(),'Shop Now')]"));
            shopNowBtn.click();
            Thread.sleep(3000);

            // Validate URL change or scroll behavior
            String currentURL = driver.getCurrentUrl();

            if (!currentURL.contains("category") && !currentURL.contains("#arrivals")) {
                System.out.println("TEST 022 FAIL: Clicking 'Shop Now' did NOT navigate to any section.");
            } else {
                System.out.println("TEST 022 PASS: 'Shop Now' navigated correctly.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ShopNow_Navigation_Failed");
        } finally {
            browserClose();
        }
    }
}
