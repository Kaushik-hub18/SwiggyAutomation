package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SwiggyAutomation extends BaseTest {

    public static void automateSwiggy() throws InterruptedException {
        driver.get("https://www.swiggy.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Sign In
        WebElement signInBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Sign In']")));
        js.executeScript("arguments[0].click();", signInBtn);
        System.out.println("✅ 'Sign In' clicked.");
        Thread.sleep(1000);

        WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("mobile")));
        phoneInput.sendKeys("7569078559");
        Thread.sleep(1000);

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Login') or contains(text(),'Continue')]")));
        loginBtn.click();
        System.out.println("📲 Phone entered. Waiting for OTP verification...");
        Thread.sleep(30000); // Manual OTP entry

        System.out.println("🌐 Page Title After Login: " + driver.getTitle());
        System.out.println("🔗 Current URL After Login: " + driver.getCurrentUrl());
        Thread.sleep(1500);

        // 2. Select Saved Location 'Room'
        WebElement locationBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("span._1wAM-")));
        js.executeScript("arguments[0].click();", locationBtn);
        System.out.println("📍 Location selector clicked.");
        Thread.sleep(1200);

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[placeholder='Search for area, street name..']")));
        searchBox.sendKeys("Room");
        Thread.sleep(2000);

        WebElement roomOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='_1EXbO' and text()='Room']")));
        roomOption.click();
        System.out.println("🏠 'Room' location selected.");
        Thread.sleep(1500);

        // 3. Search Restaurant
        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Search']")));
        js.executeScript("arguments[0].click();", searchBtn);
        System.out.println("🔍 Clicked search button.");
        Thread.sleep(1200);

        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search for restaurants and food']")));
        searchInput.sendKeys("Chandrika Tiffins Grand");
        Thread.sleep(2000);

        WebElement suggestion = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='_38J4H']/b[text()='Chandrika']")));
        suggestion.click();
        System.out.println("🏪 Restaurant suggestion clicked.");
        Thread.sleep(1500);

        WebElement restCard = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-testid='resturant-card-name' and text()='Chandrika Tiffins Grand']")));
        restCard.click();
        System.out.println("🍴 Opened Chandrika Tiffins Grand restaurant.");
        Thread.sleep(1500);

        // 4. Search Dish: Rava Dosa
        WebElement dishSearchBox = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Search for dishes']")));
        dishSearchBox.click();
        System.out.println("🍽 Opened dish search.");
        Thread.sleep(1000);

        WebElement inputDish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Search in Chandrika Tiffins Grand']")));
        inputDish.sendKeys("rava dosa");
        Thread.sleep(2000);

        // 5. Add Button
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(@class,'add-button-center-container') and .//div[text()='Add']]")));
        js.executeScript("arguments[0].click();", addBtn);
        System.out.println("✅ Rava Dosa added to cart.");
        Thread.sleep(2000);

        // 6. Wait for 'View Cart'
        WebElement viewCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("view-cart-btn")));
        js.executeScript("arguments[0].scrollIntoView(true);", viewCart);
        js.executeScript("arguments[0].click();", viewCart);
        System.out.println("🛒 View Cart clicked.");
        Thread.sleep(1500);

        // 7. Deliver Here
        WebElement deliverHere = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[text()='Room']/following::div[text()='Deliver Here']")));
        js.executeScript("arguments[0].scrollIntoView(true);", deliverHere);
        js.executeScript("arguments[0].click();", deliverHere);
        System.out.println("📦 Deliver Here button clicked.");
        Thread.sleep(2500);

        // 8. Increase Quantity
        WebElement plusInCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='BbiqG' and text()='+']")));
        plusInCart.click();
        System.out.println("➕ Increased item quantity to 2.");
        Thread.sleep(1500);

        // 9. Final Amount
        WebElement amount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div._1Qyhr")));
        System.out.println("💰 Amount to Pay: ₹" + amount.getText());
    }
}
