package TS_001;

import Setup_Browser.setup;

public class TC_001 extends setup {

    public static void main(String[] args) {
        TC_001 obj = new TC_001();
        obj.verifyPageLoadsSuccessfully();
    }

    // Test Case 001: Verify the page loads successfully
    public void verifyPageLoadsSuccessfully() {

        try {
            browserSetup();
            driver.get("https://website-akshay.netlify.app/");
            Thread.sleep(2000);

            String pageTitle = driver.getTitle();

            if (!pageTitle.isEmpty()) {
                System.out.println("TEST 001 PASS: Page loaded successfully without any errors.");
            } else {
                System.out.println("TEST 001 FAIL: Page title not found, loading issue detected.");
            }

        } catch (Exception e) {
            System.out.println("Exception Found: " + e.getMessage());
            takeScreenshot("Page_Load_Failed");
        } finally {
            browserClose();
        }
    }
}
