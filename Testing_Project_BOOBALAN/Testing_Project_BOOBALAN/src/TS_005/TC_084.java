package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;
import org.openqa.selenium.interactions.Actions;

public class TC_084 extends setup {

    public static void main(String[] args) {
        TC_084 obj = new TC_084();
        obj.verifyTabNavigationForCards();
    }

    public void verifyTabNavigationForCards() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> cards = driver.findElements(By.cssSelector(".category-card"));

            if (cards.size() == 0) {
                System.out.println("TEST TC_084 FAIL: No category cards found.");
                return;
            }

            Actions action = new Actions(driver);
            boolean allFocusable = true;

            for (int i = 0; i < cards.size(); i++) {
                action.sendKeys("\u0009").perform();
                Thread.sleep(500);

                if (!cards.get(i).equals(driver.switchTo().activeElement())) {
                    allFocusable = false;
                    break;
                }
            }

            if (allFocusable) {
                System.out.println("TEST TC_084 PASS: All cards are focusable using keyboard TAB.");
            } else {
                System.out.println("TEST TC_084 FAIL: One or more cards are not focusable via keyboard.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("TabNavigation_Failed");
        } finally {
            browserClose();
        }
    }
}
