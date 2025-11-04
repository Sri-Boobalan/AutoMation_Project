package TS_002;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_017 extends setup {

    public static void main(String[] args) {
        TC_017 obj = new TC_017();
        obj.verifyHeroSectionVisibility();
    }

    // Test Case 017: Verify hero/banner section visibility
    public void verifyHeroSectionVisibility() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            // Locate Hero section container (adjust selector if needed)
            WebElement heroSection = driver.findElement(By.cssSelector(".hero-section, .banner, #hero, .home-banner"));

            if (heroSection.isDisplayed()) {
                System.out.println("TEST 017 PASS: Hero/banner section is visible on page load.");
            } else {
                System.out.println("TEST 017 FAIL: Hero/banner section is NOT visible.");
                takeScreenshot("Hero_Section_Not_Visible");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Hero_Section_Exception");
        } finally {
            browserClose();
        }
    }
}
