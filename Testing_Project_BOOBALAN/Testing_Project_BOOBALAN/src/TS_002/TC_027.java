package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_027 extends setup {

    public static void main(String[] args) {
        TC_027 obj = new TC_027();
        obj.verifyBackgroundAccessibility();
    }

    public void verifyBackgroundAccessibility() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate the section with background or hero banner
            WebElement heroSection = driver.findElement(By.cssSelector(".hero, .banner, section"));

            String ariaLabel = heroSection.getAttribute("aria-label");
            String role = heroSection.getAttribute("role");

            if (ariaLabel != null || role != null) {
                System.out.println("TEST TC_027 PASS: Background section has proper accessibility attributes.");
            } else {
                System.out.println("TEST TC_027 FAIL: Accessibility attributes missing.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Accessibility_Check_Failed");
        } finally {
            browserClose();
        }
    }
}
