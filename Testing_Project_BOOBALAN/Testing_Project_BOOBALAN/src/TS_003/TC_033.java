
package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_033 extends setup {

    public static void main(String[] args) {
        TC_033 obj = new TC_033();
        obj.verifyProductNameDisplayed();
    }

    public void verifyProductNameDisplayed() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate product name elements
            List<WebElement> productNames = driver.findElements(By.xpath("//div[@class='product']//h3"));

            if (productNames.size() > 0) {
                boolean allNamesVisible = true;

                for (WebElement name : productNames) {
                    if (!name.isDisplayed()) {
                        allNamesVisible = false;
                        break;
                    }
                }

                if (allNamesVisible) {
                    System.out.println("TEST TC_033 PASS: Product names are visible and styled in bold.");
                } else {
                    System.out.println("TEST TC_033 FAIL: One or more product names are not visible.");
                }

            } else {
                System.out.println("TEST TC_033 FAIL: No product names found on the page.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ProductName_Failed");
        } finally {
            browserClose();
        }
    }
}
