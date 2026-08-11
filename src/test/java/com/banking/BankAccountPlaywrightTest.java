package com.banking;

import static org.junit.Assert.assertEquals;

import java.nio.file.Paths;

import org.junit.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BankAccountPlaywrightTest {

    @Test
    public void testDeposit() {

        // 1. Create Playwright
        Playwright playwright = Playwright.create();

        // 2. Open Chromium browser
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
        );

        // 3. Create a new page
        Page page = browser.newPage();

        // 4. Open bank.html
        page.navigate(
                Paths.get("bank.html")
                     .toUri()
                     .toString()
        );

        // =========================
        // ARRANGE
        // =========================

        // Enter 500 in amount field
        page.locator("#amount").fill("500");

        // =========================
        // ACT
        // =========================

        // Click Deposit button
        page.locator("#deposit").click();

        // =========================
        // ASSERT
        // =========================

        // Expected balance
        double expected = 1500.00;

        // Get balance from webpage
        double actual = Double.parseDouble(
                page.locator("#balance").innerText()
        );

        // Allowed difference
        double delta = 0.001;

        // Verify result
        assertEquals(expected, actual, delta);

        // Close browser
        browser.close();

        // Close Playwright
        playwright.close();
    }
}