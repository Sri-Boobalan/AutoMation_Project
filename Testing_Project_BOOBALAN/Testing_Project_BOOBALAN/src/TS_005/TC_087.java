package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_087 extends setup {

    public static void main(String[] args) {
        TC_087 obj = new TC_087();
        obj.verifyCardVisualConsistency();
    }

    public void verifyCardVisualConsistency() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> cards = driver.findElements(By.cssSelector(".category-card"));

            if (cards.size() == 0) {
                System.out.println("TEST TC_087 FAIL: No category cards found.");
                return;
            }

            String referenceRadius = cards.get(0).getCssValue("border-radius");
            String referenceShadow = cards.get(0).getCssValue("box-shadow");
            boolean consistent = true;

            for (WebElement card : cards) {
                String radius = card.getCssValue("border-radius");
                String shadow = card.getCssValue("box-shadow");

                if (!radius.equals(referenceRadius) || !shadow.equals(referenceShadow)) {
                    consistent = false;
                    break;
                }
            }

            if (!consistent) {
                System.out.println("TEST TC_087 PASS: Some cards do not follow same corner and elevation design.");
            } else {
                System.out.println("TEST TC_087 FAIL: All cards follow same design, expected inconsistency.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("VisualConsistency_Failed");
        } finally {
            browserClose();
        }
    }
}
