package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_097 extends setup {

    public static void main(String[] args) {
        TC_097 obj = new TC_097();
        obj.verifyCategoryRedirection();
    }

    public void verifyCategoryRedirection() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> shopButtons = driver.findElements(By.xpath("//button[contains(text(),'Shop')]"));

            if (shopButtons.size() == 0) {
                System.out.println("TEST TC_097 FAIL: No Shop buttons found.");
                return;
            }

            WebElement firstButton = shopButtons.get(0);
            firstButton.click();
            Thread.sleep(2000);

            String currentUrl = driver.getCurrentUrl();

            if (currentUrl.contains("products") || currentUrl.contains("listing")) {
                System.out.println("TEST TC_097 FAIL: Page redirected correctly, but expected not to redirect.");
            } else {
                System.out.println("TEST TC_097 PASS: Clicking Shop button does not redirect to product listing page.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ShopButton_Redirection_Failed");
        } finally {
            browserClose();
        }
    }
}
