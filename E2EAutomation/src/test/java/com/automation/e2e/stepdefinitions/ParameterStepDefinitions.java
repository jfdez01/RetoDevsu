package com.automation.e2e.stepdefinitions;

import com.automation.e2e.stepdefinitions.CommonSteps;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.annotations.ClearCookiesPolicy;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class ParameterStepDefinitions {

    @ParameterType(".*")
    public Actor actor(String actorName) {
        return OnStage.theActorCalled(actorName);
    }
    private static final Logger LOGGER = LoggerFactory.getLogger(CommonSteps.class);
    @Managed(uniqueSession = true, clearCookies = ClearCookiesPolicy.BeforeEachTest)
    private WebDriver hisBrowser;
    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
        Actor actor = actor("Jorge");
        theActorInTheSpotlight().can(BrowseTheWeb.with(hisBrowser));
        getVersionBrow();
    }

    public void getVersionBrow() {
        WebDriver driver = BrowseTheWeb.as(theActorInTheSpotlight()).getDriver();
        Capabilities capabilities = ((HasCapabilities) driver).getCapabilities();
        LOGGER.info("VERSION DEL NAVEGADOR --> " + capabilities.getBrowserVersion());
    }
}
