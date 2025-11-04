package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_037 extends setup {

    public static void main(String[] args) {
        TC_037 obj = new TC_037();
        obj.verifyResponsiveProductCards();
    }

    public void verifyResponsiveProductCards() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Check card count in desktop view
            List<WebElement> cardsDesktop = driver.findElements(By.className("card"));
            int desktopCount = cardsDesktop.size();

            // Resize to mobile view
            driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667));
            Thread.sleep(2000);

            // Check card count again
            List<WebElement> cardsMobile = driver.findElements(By.className("card"));
            int mobileCount = cardsMobile.size();

            if (desktopCount == mobileCount) {
                System.out.println("TEST TC_037 PASS: Product cards are responsive and adapt on resize.");
            } else {
                System.out.println("TEST TC_037 FAIL: Card rendering changed incorrectly on resize.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ResponsiveCard_Failed");
        } finally {
            browserClose();
        }
    }
}
