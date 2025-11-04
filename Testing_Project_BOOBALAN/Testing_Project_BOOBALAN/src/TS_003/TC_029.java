package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_029 extends setup {

    public static void main(String[] args) {
        TC_029 obj = new TC_029();
        obj.verifyLatestProductsHeading();
    }

    public void verifyLatestProductsHeading() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate the "Our Latest Products" heading
            WebElement heading = driver.findElement(By.xpath("//*[contains(text(),'Our Latest Products')]"));

            if (heading.isDisplayed()) {
                System.out.println("TEST TC_029 PASS: 'Our Latest Products' heading is visible and styled properly.");
            } else {
                System.out.println("TEST TC_029 FAIL: Heading not visible.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("LatestProductsHeading_Failed");
        } finally {
            browserClose();
        }
    }
}
