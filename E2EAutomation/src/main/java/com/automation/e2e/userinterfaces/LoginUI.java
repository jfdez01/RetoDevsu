package com.automation.e2e.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import java.time.Duration;

public class LoginUI {
    public static final Target TXT_USERNAME = Target.the("User Name")
            .located(By.id("user-name"));
    public static final Target TXT_PASS = Target.the("Saucedemo password")
            .located(By.id("password"));
    public static final Target BTN_LOGIN = Target.the("Login confirm button")
            .located(By.id("login-button"));


    private LoginUI() {
        throw new IllegalStateException("Utility class");
    }
}
