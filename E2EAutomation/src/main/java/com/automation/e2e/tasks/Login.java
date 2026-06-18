package com.automation.e2e.tasks;

import com.automation.e2e.exceptions.ExceptionsGenerals;
import com.automation.e2e.userinterfaces.LoginUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.NoSuchElementException;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class Login implements Task{
    private static final Logger LOGGER = LoggerFactory.getLogger(Login.class);
    private String user;
    private String password;
    public Login(String user, String password) {

        this.user = user;

        this.password = password;
    }
    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
        actor.attemptsTo(
                WaitUntil.the(LoginUI.TXT_USERNAME, isVisible()),
                Enter.theValue(user).into(LoginUI.TXT_USERNAME),
                Enter.theValue(password).into(LoginUI.TXT_PASS),
                Click.on(LoginUI.BTN_LOGIN),
                Switch.toTheOtherWindow()
        );
        } catch (NoSuchElementException e) {
            throw new ExceptionsGenerals(ExceptionsGenerals.MESSAGE_ELEMENT_NOT_FOUND, e);
        } catch (Exception e) {
            LOGGER.error("SEE THE JSON");
        }
    }
    public static Login ST(String user, String password) {

        return Tasks.instrumented(Login.class,user,password);
    }
}
