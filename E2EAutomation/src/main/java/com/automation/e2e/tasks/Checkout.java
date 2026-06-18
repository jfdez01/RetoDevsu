package com.automation.e2e.tasks;

import com.automation.e2e.dataFactory.CheckoutDataFactory;
import com.automation.e2e.interactions.Helpers;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;


import static com.automation.e2e.userinterfaces.CheckoutUI.*;


public class Checkout implements Task {
    private String FirtsName = CheckoutDataFactory.generateFirstName();
    private String LastName = CheckoutDataFactory.generateLastName();
    private String Zipcode = CheckoutDataFactory.generateZipCode();

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(FirtsName).into(TXT_FIRST_NAME),
                Enter.theValue(LastName).into(TXT_LAST_NAME),
                Enter.theValue(Zipcode).into(TXT_ZIP_CODE),
                Click.on(BTN_CONTINUE)
        );
        Helpers.sleepSeconds(1);
        actor.attemptsTo(
                Scroll.to(BTN_FINISH),
                Click.on(BTN_FINISH)
        );
        Helpers.sleepSeconds(1);
    }
    public static Checkout ST() {
        return Tasks.instrumented(Checkout.class);
    }

}