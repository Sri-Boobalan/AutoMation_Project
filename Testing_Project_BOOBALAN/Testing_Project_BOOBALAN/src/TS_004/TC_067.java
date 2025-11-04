package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_067 extends setup {

    public static void main(String[] args) {
        TC_067 obj = new TC_067();
        obj.verifyStickyFooter();
    }

    public void verifyStickyFooter() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            WebElement footer = driver.findElement(By.tagName("footer"));
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
            Thread.sleep(2000);

            String position = footer.getCssValue("position");

            if (position.contains("fixed")) {
                System.out.println("TEST TC_067 PASS: Footer remains fixed at the bottom while scrolling.");
            } else {
                System.out.println("TEST TC_067 FAIL: Footer does not remain fixed.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("StickyFooter_Failed");
        } finally {
            browserClose();
        }
    }
}
