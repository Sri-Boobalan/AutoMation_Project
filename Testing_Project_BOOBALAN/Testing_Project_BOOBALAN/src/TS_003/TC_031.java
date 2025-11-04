package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_031 extends setup {

    public static void main(String[] args) {
        TC_031 obj = new TC_031();
        obj.verifyProductImages();
    }

    public void verifyProductImages() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            // Locate all product images
            List<WebElement> productImages = driver.findElements(By.xpath("//div[@class='product']//img"));

            if (productImages.size() > 0) {
                boolean allVisible = true;

                for (WebElement img : productImages) {
                    if (!img.isDisplayed()) {
                        allVisible = false;
                        break;
                    }
                }

                if (allVisible) {
                    System.out.println("TEST TC_031 PASS: All product images are properly loaded and displayed.");
                } else {
                    System.out.println("TEST TC_031 FAIL: One or more product images are not visible.");
                }

            } else {
                System.out.println("TEST TC_031 FAIL: No product images found on the page.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("ProductImages_Failed");
        } finally {
            browserClose();
        }
    }
}
