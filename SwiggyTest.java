package org.example;

public class SwiggyTest {
    public static void main(String[] args) throws InterruptedException {
        BaseTest.getDriver();
        SwiggyAutomation.automateSwiggy();
        BaseTest.driver.quit();
    }
}
