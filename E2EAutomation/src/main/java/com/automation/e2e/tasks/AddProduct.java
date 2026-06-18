package com.automation.e2e.tasks;

import com.automation.e2e.userinterfaces.AddProductUI;
import com.automation.e2e.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;


public class AddProduct implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(AddProductUI.ADD_PRODUCT(Constants.PRODUCT_ONE)),
                Click.on(AddProductUI.ADD_PRODUCT(Constants.PRODUCT_TWO))
        );


    }
    public static AddProduct ST(){
        return Tasks.instrumented(AddProduct.class);
    }

}

