package com.automation.e2e.runners;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        tags = "@PurchaseSauceDemo",
        glue = "com.automation.e2e.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)
public  class Runner {
        private Runner() {

        throw new IllegalStateException("Runner class");

    }
}
