package com.automation.e2e.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AddProductUI {

    public static Target ADD_PRODUCT(String productName) {
           return Target.the("Add to cart button")
                .located(By.cssSelector("[data-test='add-to-cart-" + productName + "']"));
    }

    private AddProductUI() {
        throw new IllegalStateException("Utility class");
    }
}


