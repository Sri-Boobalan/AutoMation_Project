package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_059 extends setup {

    public static void main(String[] args) {
        TC_059 obj = new TC_059();
        obj.verifyFooterVisibleAtBottom();
    }

    public void verifyFooterVisibleAtBottom() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            WebElement footer = driver.findElement(By.tagName("footer"));

            if (footer.isDisplayed()) {
                System.out.println("TEST TC_059 PASS: Footer is visible at the bottom of the page.");
            } else {
                System.out.println("TEST TC_059 FAIL: Footer is not visible at the bottom.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Footer_Visibility_Failed");
        } finally {
            browserClose();
        }
    }
}
