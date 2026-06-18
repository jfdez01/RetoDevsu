package com.automation.e2e.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ViewCartUI {

    public static final Target BTN_VIEW_CART = Target.the("View Cart button")
            .located(By.id("shopping_cart_container"));

    public static final Target BTN_CHECKOUT = Target.the("Checkout button")
            .located(By.id("checkout"));

    private ViewCartUI() {
        throw new IllegalStateException("Utility class");
    }
}
