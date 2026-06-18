package com.automation.e2e.tasks;

import com.automation.e2e.interactions.Helpers;
import com.automation.e2e.utils.MapUrl;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import java.util.Map;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class OpenBrowser implements Task {

    private static final String URLSAUCEDEMO="URLSAUCEDEMO";


    @Override
    public <T extends Actor> void performAs(T actor) {

        Map<String, String> urlsEnviroment = MapUrl.urlInit();
        theActorInTheSpotlight().attemptsTo(Open.url(urlsEnviroment.get(URLSAUCEDEMO)));
        Helpers.sleepSeconds(2);
    }

    public static OpenBrowser ST() {

        return Tasks.instrumented(OpenBrowser.class);
    }

}
