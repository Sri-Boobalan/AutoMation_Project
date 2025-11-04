package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_061 extends setup {

    public static void main(String[] args) {
        TC_061 obj = new TC_061();
        obj.verifyCopyrightAlignment();
    }

    public void verifyCopyrightAlignment() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            WebElement copyright = driver.findElement(By.xpath("//*[contains(text(),'©')]"));
            String alignment = copyright.getCssValue("text-align");

            if (alignment.equals("center") || alignment.equals("middle")) {
                System.out.println("TEST TC_061 PASS: Copyright text is visually center aligned.");
            } else {
                System.out.println("TEST TC_061 FAIL: Copyright text alignment is incorrect.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("CopyrightAlignment_Failed");
        } finally {
            browserClose();
        }
    }
}
