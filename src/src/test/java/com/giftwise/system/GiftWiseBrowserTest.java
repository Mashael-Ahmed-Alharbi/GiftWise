package com.giftwise.system;

import com.giftwise.config.Db;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.Duration;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import static org.junit.jupiter.api.Assertions.*;

class GiftWiseBrowserTest {

    @Test
    void proposalWorkflowAndInvalidInput() throws Exception {
        Assumptions.assumeTrue(Boolean.getBoolean("giftwise.e2e"));

        String base = System.getProperty("giftwise.baseUrl", "http://localhost:8080/GiftWise");
        String email = "giftwise.member." + UUID.randomUUID() + "@gmail.com";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1366,900");
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            driver.get(base + "/register");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fullName"))).sendKeys("New Member");
            driver.findElement(By.id("email")).sendKeys(email);
            driver.findElement(By.id("password")).sendKeys("12345678");
            driver.findElement(By.id("confirmPassword")).sendKeys("12345678");
            driver.findElement(By.cssSelector("form[action$='/register'] button[type='submit']")).click();

            wait.until(ExpectedConditions.urlToBe(base + "/login"));
            assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='status']")))
                    .getText().contains("Account created"));
            System.out.println("Registration passed");

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("email"))).sendKeys(email);
            driver.findElement(By.id("password")).sendKeys("12345678");
            driver.findElement(By.cssSelector("form[action$='/login'] button[type='submit']")).click();

            wait.until(ExpectedConditions.urlToBe(base + "/home"));
            assertEquals("New Member", wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".user-name"))).getText());
            System.out.println("Login passed");

            driver.get(base + "/find");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("age"))).sendKeys("23");
            new Select(driver.findElement(By.id("occasion"))).selectByVisibleText("Graduation");
            driver.findElement(By.cssSelector("input[name='interest'][value='1']")).click();
            driver.findElement(By.cssSelector("input[name='interest'][value='2']")).click();
            driver.findElement(By.id("budget")).sendKeys("150");
            driver.findElement(By.cssSelector("#find-form button[type='submit']")).click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("results")));
            List<WebElement> cards = driver.findElements(By.cssSelector(".gift-card"));
            assertEquals(5, cards.size());
            assertTrue(driver.findElement(By.id("results")).getText().contains("Why this gift?"));

            for (WebElement price : driver.findElements(By.cssSelector(".gift-card .price"))) {
                assertTrue(Double.parseDouble(price.getText().replace(" SAR", "")) <= 150);
            }
            System.out.println("Recommendations and budget passed");

            String firstId = cards.get(0).getAttribute("data-gift-id");
            String secondId = cards.get(1).getAttribute("data-gift-id");
            assertNotEquals(firstId, secondId);
            saveGift(driver, wait, firstId);
            saveGift(driver, wait, secondId);

            driver.get(base + "/saved");
            wait.until(ExpectedConditions.numberOfElementsToBe(By.cssSelector("tbody tr"), 2));
            assertEquals(2, driver.findElements(By.cssSelector("tbody tr")).size());
            System.out.println("Saved gifts passed");

            driver.get(base + "/find?search=1&age=-1&occasion=2&interest=1&budget=150");
            assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("form-error"))).isDisplayed());
            System.out.println("Invalid input passed");

            driver.get(base + "/admin");
            assertTrue(driver.findElement(By.tagName("body")).getText().contains("do not have permission"));
            System.out.println("Admin access restriction passed");
        } catch (RuntimeException | AssertionError e) {
            System.err.println("Browser URL: " + driver.getCurrentUrl());
            System.err.println("Page title: " + driver.getTitle());
            System.err.println("Page text: " + driver.findElement(By.tagName("body")).getText());
            throw e;
        } finally {
            try {
                driver.quit();
            } finally {
                try (Connection c = Db.open();
                     PreparedStatement p = c.prepareStatement("DELETE FROM users WHERE email=?")) {
                    p.setString(1, email);
                    p.executeUpdate();
                }
            }
        }
    }

    private void saveGift(WebDriver driver, WebDriverWait wait, String id) {
        By button = By.cssSelector(".gift-card[data-gift-id='" + id + "'] form button");
        WebElement saveButton = wait.until(ExpectedConditions.elementToBeClickable(button));
        saveButton.click();
        wait.until(ExpectedConditions.stalenessOf(saveButton));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("results")));
        String notice = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[role='status']"))).getText();
        assertTrue(notice.contains("Gift saved") || notice.contains("already saved"));
    }
}
