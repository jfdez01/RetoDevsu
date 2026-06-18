package com.automation.e2e.questions;


import com.automation.e2e.exceptions.AssertionOrder;
import com.automation.e2e.userinterfaces.CheckoutUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class OrderStatus implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        String actualMessage = Text.of(CheckoutUI.TXT_ORDER_CREATION).answeredBy(actor);
        return actualMessage.equals(AssertionOrder.VALIDATE_ORDER_CREATION);
    }

    public static OrderStatus validateMessage() {
        return new OrderStatus();
    }
}