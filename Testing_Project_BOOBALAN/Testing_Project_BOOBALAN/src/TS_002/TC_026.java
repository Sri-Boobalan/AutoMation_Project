package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_026 extends setup {

    public static void main(String[] args) {
        TC_026 obj = new TC_026();
        obj.verifyShopNowTabFocus();
    }

    public void verifyShopNowTabFocus() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Press TAB multiple times to reach the button
            WebElement body = driver.findElement(By.tagName("body"));
            for (int i = 0; i < 6; i++) {
                body.sendKeys(Keys.TAB);
                Thread.sleep(500);
            }

            // Check focused element
            WebElement focusedElement = driver.switchTo().activeElement();

            if (focusedElement.getText().equalsIgnoreCase("Shop Now")) {
                System.out.println("TEST TC_026 PASS: Shop Now button is focusable via keyboard.");
            } else {
                System.out.println("TEST TC_026 FAIL: Shop Now button is NOT focusable via keyboard.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ShopNow_Tab_Failed");
        } finally {
            browserClose();
        }
    }
}
