package TS_005;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_076 extends setup {

    public static void main(String[] args) {
        TC_076 obj = new TC_076();
        obj.verifyCategoriesVisibility();
    }

    public void verifyCategoriesVisibility() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            WebElement heading = driver.findElement(By.xpath("//*[contains(text(),'Categories')]"));
            List<WebElement> categoryItems = driver.findElements(By.cssSelector(".category-card"));

            if (heading.isDisplayed() && categoryItems.size() > 0) {
                System.out.println("TEST TC_076 PASS: Categories heading and items are visible.");
            } else {
                System.out.println("TEST TC_076 FAIL: Categories heading or items are not visible.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Categories_Visibility_Failed");
        } finally {
            browserClose();
        }
    }
}
