
package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_035 extends setup {

    public static void main(String[] args) {
        TC_035 obj = new TC_035();
        obj.verifyBuyNowButton();
    }

    public void verifyBuyNowButton() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate Buy Now buttons
            List<WebElement> buyButtons = driver.findElements(By.xpath("//button[contains(text(),'Buy Now')]"));

            if (buyButtons.size() > 0) {
                boolean allButtonsVisible = true;

                for (WebElement button : buyButtons) {
                    if (!button.isDisplayed()) {
                        allButtonsVisible = false;
                        break;
                    }
                }

                if (allButtonsVisible) {
                    System.out.println("TEST TC_035 PASS: 'Buy Now' button is visible on every product card.");
                } else {
                    System.out.println("TEST TC_035 FAIL: One or more 'Buy Now' buttons are not visible.");
                }

            } else {
                System.out.println("TEST TC_035 FAIL: No 'Buy Now' buttons found.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("BuyNowButton_Failed");
        } finally {
            browserClose();
        }
    }
}
