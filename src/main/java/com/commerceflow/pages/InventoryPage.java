package com.commerceflow.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class InventoryPage {
 private final WebDriver driver;
 private final WebDriverWait wait;
 private final By title=By.cssSelector("[data-test='title']"), addBackpack=By.id("add-to-cart-sauce-labs-backpack"), cart=By.cssSelector("[data-test='shopping-cart-link']"), badge=By.cssSelector("[data-test='shopping-cart-badge']");
 public InventoryPage(WebDriver driver) { this.driver=driver; wait=new WebDriverWait(driver,Duration.ofSeconds(10)); }
 public boolean loaded() { return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().equals("Products"); }
 public InventoryPage addBackpack() { wait.until(ExpectedConditions.elementToBeClickable(addBackpack)).click(); return this; }
 public int cartCount() { return Integer.parseInt(wait.until(ExpectedConditions.visibilityOfElementLocated(badge)).getText()); }
 public CartPage openCart() { wait.until(ExpectedConditions.elementToBeClickable(cart)).click(); return new CartPage(driver); }
}
