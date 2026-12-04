package com.commerceflow.ui;
import com.commerceflow.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
public abstract class BaseUiTest {
 protected WebDriver driver;
 @BeforeMethod(alwaysRun=true) public void setup() { driver=DriverFactory.create(); }
 @AfterMethod(alwaysRun=true) public void teardown() { if(driver!=null) driver.quit(); }
}
