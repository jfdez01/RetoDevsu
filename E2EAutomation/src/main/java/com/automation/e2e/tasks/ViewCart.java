package com.automation.e2e.tasks;

import com.automation.e2e.interactions.Helpers;
import com.automation.e2e.userinterfaces.AddProductUI;
import com.automation.e2e.userinterfaces.ViewCartUI;
import com.automation.e2e.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;


public class ViewCart implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(ViewCartUI.BTN_VIEW_CART)

        );
        Helpers.sleepSeconds(1);
        actor.attemptsTo(
                Click.on(ViewCartUI.BTN_CHECKOUT)

        );
    }
    public static ViewCart ST(){
        return Tasks.instrumented(ViewCart.class);
    }

}

