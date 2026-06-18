package com.automation.e2e.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutUI {

    public static final Target TXT_FIRST_NAME = Target.the("Enter first name button")
            .located(By.id("first-name"));

    public static final Target TXT_LAST_NAME = Target.the("Enter last name button")
            .located(By.id("last-name"));

    public static final Target TXT_ZIP_CODE = Target.the("Enter zip code button")
            .located(By.id("postal-code"));

    public static final Target BTN_CONTINUE = Target.the("Click continue button")
            .located(By.id("continue"));

    public static final Target BTN_FINISH = Target.the("Click finish button")
            .located(By.id("finish"));

    public static final Target TXT_ORDER_CREATION = Target.the("Click finish button")
            .located(By.xpath("//h2[contains(text(),'Thank you for your order!')]"));

    private CheckoutUI() {
        throw new IllegalStateException("Utility class");
    }
}
