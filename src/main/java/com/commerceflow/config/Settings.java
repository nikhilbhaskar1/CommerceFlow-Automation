package com.commerceflow.config;
public final class Settings {
 private Settings() {}
 public static String uiUrl() { return System.getProperty("ui.url", "https://www.saucedemo.com/"); }
 public static String apiUrl() { return System.getProperty("api.url", "https://jsonplaceholder.typicode.com"); }
 public static boolean headless() { return Boolean.parseBoolean(System.getProperty("headless", "false")); }
 public static String username() { return System.getProperty("test.username", "standard_user"); }
 public static String password() { return System.getProperty("test.password", "secret_sauce"); }
}
