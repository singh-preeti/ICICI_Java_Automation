package com.banking;


import static org.junit.Assert.assertEquals;

import org.junit.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BankAccountPlaywrightTest {

    @Test
    public void testDeposit() {

        // ============================================
        // 1. START PLAYWRIGHT
        // ============================================

        Playwright playwright = Playwright.create();


        // ============================================
        // 2. OPEN MICROSOFT EDGE
        // ============================================

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setChannel("msedge")
        );


        // ============================================
        // 3. CREATE A PAGE
        // ============================================

        Page page = browser.newPage();


        // ============================================
        // 4. OPEN LOCAL HTML FILE
        // ============================================

        String filePath = getClass()
                .getClassLoader()
                .getResource("bank.html")
                .toExternalForm();

        page.navigate(filePath);


        // ============================================
        // ARRANGE
        // ============================================

        // Enter 500 into amount textbox
        page.locator("#amount").fill("500");


        // ============================================
        // ACT
        // ============================================

        // Click Deposit button
        page.locator("#deposit").click();


        // ============================================
        // ASSERT
        // ============================================

        double expected = 1500.00;

        double actual = Double.parseDouble(
                page.locator("#balance").innerText()
        );

        double delta = 0.001;

        assertEquals(expected, actual, delta);


        // ============================================
        // CLOSE
        // ============================================

        browser.close();

        playwright.close();
    }
}
