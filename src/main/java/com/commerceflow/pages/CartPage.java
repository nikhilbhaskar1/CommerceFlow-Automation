package com.commerceflow.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class CartPage {
 private final WebDriver driver;
 private final WebDriverWait wait;
 private final By item=By.cssSelector("[data-test='inventory-item-name']"), checkout=By.id("checkout");
 public CartPage(WebDriver driver) { this.driver=driver; wait=new WebDriverWait(driver,Duration.ofSeconds(10)); }
 public String firstItemName() { return wait.until(ExpectedConditions.visibilityOfElementLocated(item)).getText(); }
 public CheckoutPage checkout() { wait.until(ExpectedConditions.elementToBeClickable(checkout)).click(); return new CheckoutPage(driver); }
}
