package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_079 extends setup {

    public static void main(String[] args) {
        TC_079 obj = new TC_079();
        obj.verifyCategoryCardUniformity();
    }

    public void verifyCategoryCardUniformity() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> cards = driver.findElements(By.cssSelector(".category-card"));

            if (cards.size() < 2) {
                System.out.println("TEST TC_079 FAIL: Not enough cards to compare.");
                return;
            }

            WebElement first = cards.get(0);
            String height = first.getCssValue("height");
            String width = first.getCssValue("width");
            String margin = first.getCssValue("margin");
            String padding = first.getCssValue("padding");

            boolean uniform = true;

            for (WebElement card : cards) {
                if (!card.getCssValue("height").equals(height) ||
                    !card.getCssValue("width").equals(width) ||
                    !card.getCssValue("margin").equals(margin) ||
                    !card.getCssValue("padding").equals(padding)) {

                    uniform = false;
                    break;
                }
            }

            if (uniform) {
                System.out.println("TEST TC_079 FAIL: All cards unexpectedly match design spacing.");
            } else {
                System.out.println("TEST TC_079 PASS: Cards do not have same height, width, margin and padding.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("CategoryCard_Uniformity_Failed");
        } finally {
            browserClose();
        }
    }
}
