package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.List;
import Setup_Browser.setup;

public class TC_042 extends setup {

    public static void main(String[] args) {
        TC_042 obj = new TC_042();
        obj.verifyHoverEffect();
    }

    public void verifyHoverEffect() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> productCards = driver.findElements(By.className("card"));
            Actions action = new Actions(driver);

            boolean hoverEffectVisible = false;

            for (WebElement card : productCards) {
                String initialStyle = card.getCssValue("transform");
                action.moveToElement(card).perform();
                Thread.sleep(1000);
                String hoverStyle = card.getCssValue("transform");

                if (!initialStyle.equals(hoverStyle)) {
                    hoverEffectVisible = true;
                    break;
                }
            }

            if (hoverEffectVisible) {
                System.out.println("TEST TC_042 PASS: Hover visual effect is working on product cards.");
            } else {
                System.out.println("TEST TC_042 FAIL: Hover visual effect is not visible.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Hover_Effect_Failed");
        } finally {
            browserClose();
        }
    }
}
