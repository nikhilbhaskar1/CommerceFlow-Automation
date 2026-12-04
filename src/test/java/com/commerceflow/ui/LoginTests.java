package com.commerceflow.ui;
import com.commerceflow.config.Settings;
import com.commerceflow.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;
public class LoginTests extends BaseUiTest {
 @Test(groups={"ui","smoke"}) public void validLoginShowsInventory() {
  Assert.assertTrue(new LoginPage(driver).open().login(Settings.username(),Settings.password()).loaded());
 }
 @Test(groups={"ui","negative"}) public void invalidLoginShowsError() {
  LoginPage login=new LoginPage(driver).open(); login.login("invalid_user","invalid_password");
  Assert.assertTrue(login.errorMessage().contains("Username and password do not match"));
 }
}
