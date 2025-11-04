package TS_003;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.List;
import Setup_Browser.setup;

public class TC_039 extends setup {

    public static void main(String[] args) {
        TC_039 obj = new TC_039();
        obj.validatePriceFormat();
    }

    public void validatePriceFormat() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(3000);

            List<WebElement> prices = driver.findElements(By.className("price"));
            boolean formatCorrect = true;

            for (WebElement price : prices) {
                String priceText = price.getText();

                if (!(priceText.startsWith("$") && priceText.substring(1).matches("\\d+(\\.\\d{2})?"))) {
                    formatCorrect = false;
                    break;
                }
            }

            if (formatCorrect) {
                System.out.println("TEST TC_039 PASS: Price format is correct.");
            } else {
                System.out.println("TEST TC_039 FAIL: Price format is incorrect.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Price_Format_Failed");
        } finally {
            browserClose();
        }
    }
}
