package TS_004;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Setup_Browser.setup;

public class TC_063 extends setup {

    public static void main(String[] args) {
        TC_063 obj = new TC_063();
        obj.verifyBrandColor();
    }

    public void verifyBrandColor() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            WebElement brand = driver.findElement(By.xpath("//*[contains(text(),'Viper Clothings')]"));
            String color = brand.getCssValue("color");

            if (color.contains("255, 0, 0") || color.equalsIgnoreCase("red")) {
                System.out.println("TEST TC_063 PASS: 'Viper Clothings' is highlighted in red and clearly visible.");
            } else {
                System.out.println("TEST TC_063 FAIL: Brand text is not styled in red.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("BrandColor_Failed");
        } finally {
            browserClose();
        }
    }
}
