package com.automation.e2e.stepdefinitions;

import com.automation.e2e.models.Users;
import com.automation.e2e.tasks.Login;
import com.automation.e2e.utils.MapUsers;
import net.serenitybdd.screenplay.Actor;
import io.cucumber.java.en.Given;
import com.automation.e2e.tasks.OpenBrowser;


public class CommonSteps {
    MapUsers mapUser = new MapUsers();
    Users dateUser = mapUser.init();
    @Given("{actor} want to login to web page ST as Customer")
    public void jorgeWantToLoginToWebPageSTasCustomer(Actor actor) {
        actor.attemptsTo(OpenBrowser.ST(),
                Login.ST(dateUser.getUserAdmin(), dateUser.getPasswordAdmin())   );
    }
}