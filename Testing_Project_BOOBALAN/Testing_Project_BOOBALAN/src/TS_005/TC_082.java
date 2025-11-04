package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_082 extends setup {

    public static void main(String[] args) {
        TC_082 obj = new TC_082();
        obj.verifyCategoryNavigation();
    }

    public void verifyCategoryNavigation() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> categoryCards = driver.findElements(By.cssSelector(".category-card"));

            if (categoryCards.size() == 0) {
                System.out.println("TEST TC_082 FAIL: No category cards found.");
                return;
            }

            String currentUrl = driver.getCurrentUrl();
            categoryCards.get(0).click();
            Thread.sleep(2000);
            String newUrl = driver.getCurrentUrl();

            if (!newUrl.equals(currentUrl)) {
                System.out.println("TEST TC_082 PASS: Category navigation successful.");
            } else {
                System.out.println("TEST TC_082 FAIL: Clicking category card does not navigate to another page.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("CategoryNavigation_Failed");
        } finally {
            browserClose();
        }
    }
}
